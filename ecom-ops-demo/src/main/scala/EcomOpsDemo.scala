import org.apache.spark.{SparkConf, SparkContext}

object EcomOpsDemo {

  def main(args: Array[String]): Unit = {
    val conf = new SparkConf().setAppName("EcomOpsDemo").setMaster("local[*]")
    val sc = new SparkContext(conf)

    val base = if (args.nonEmpty) args(0) else "data"

    val orders = sc.textFile(s"$base/orders.csv").filter(!_.startsWith("order_id"))
    val products = sc.textFile(s"$base/products.csv").filter(!_.startsWith("product_id"))
    val users = sc.textFile(s"$base/users.csv").filter(!_.startsWith("user_id"))
    val behave = sc.textFile(s"$base/user_behavior.csv").filter(!_.startsWith("behavior_id"))

    val valid = orders.filter { line =>
      val st = line.split(",")(8)
      st != "退款" && st != "待付款"
    }
    println(s"订单总数=${orders.count()}，有效订单数=${valid.count()}")

    val pidAmount = valid.map { line =>
      val a = line.split(",")
      (a(2), a(5).toDouble)
    }.reduceByKey(_ + _)

    val prodKV = products.map { line =>
      val a = line.split(",")
      (a(0), (a(1), a(2)))
    }
    val pidAmountNamed = pidAmount.join(prodKV).map {
      case (pid, (amt, (name, cate))) => (pid, name, cate, amt)
    }
    println("==== 商品销售额 TOP5 ====")
    pidAmountNamed.sortBy(_._4, false).take(5).foreach(println)

    val cateAmount = pidAmountNamed.map(x => (x._3, x._4)).reduceByKey(_ + _)
    println("==== 品类销售额 ====")
    cateAmount.sortBy(_._2, false).collect().foreach(println)

    val userGoods = valid.map { line =>
      val a = line.split(",")
      (a(1), a(2))
    }.groupByKey()
    println("==== 每位用户的购买记录（去重后） ====")
    userGoods.map { case (uid, it) =>
      val set = it.toSet
      (uid, set.size, set.mkString("|"))
    }.collect().sortBy(_._1).foreach(println)

    val userProv = users.map { line =>
      val a = line.split(",")
      (a(0), a(4))
    }
    val orderKV = valid.map { line => (line.split(",")(1), 1) }
    val provCount = orderKV.join(userProv).map { case (_, (cnt, prov)) => (prov, cnt) }
      .reduceByKey(_ + _)
    println("==== 各省下单量 ====")
    provCount.sortBy(_._2, false).collect().foreach(println)

    println(s"行为日志 PV=${behave.count()}，UV=${behave.map(_.split(",")(1)).distinct().count()}")
    println("==== 行为类型分布 ====")
    behave.map(line => (line.split(",")(4), 1)).reduceByKey(_ + _).collect().foreach(println)

    val (sum, cnt) = valid.map(l => (l.split(",")(5).toDouble, 1L))
      .aggregate((0.0, 0L))(
        (acc, v) => (acc._1 + v._1, acc._2 + v._2),
        (a, b) => (a._1 + b._1, a._2 + b._2)
      )
    println(f"有效销售额=$sum%.0f 元，订单数=$cnt，平均客单价=${sum / cnt}%.2f 元")

    sc.stop()
  }
}
