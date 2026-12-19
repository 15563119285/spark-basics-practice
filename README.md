# Spark 大数据基础练习

本仓库汇总两个 Spark/Scala 入门项目，用于记录 RDD 算子、Maven 工程和本地数据统计练习。

## 项目内容

| 目录 | 内容 | 主要技术 |
|---|---|---|
| `wordcount/` | 读取文本文件，统计单词出现次数 | Scala、Spark RDD、Maven |
| `ecom-ops-demo/` | 基于订单、商品、用户和行为 CSV 做销售额、品类、省份、UV/PV、客单价等统计 | Scala、Spark Core、RDD、CSV |

## 运行环境

- JDK 8/17（按课程 Spark 版本选择）
- Scala 2.12/2.13
- Maven
- 本地模式可直接运行，不需要完整 Hadoop 集群

## WordCount

```bash
cd wordcount
mvn clean package
spark-submit --master local[*] \
  --class com.spark.WordCount \
  target/spark-wordcount-1.0-SNAPSHOT.jar \
  data/words.txt
```

## 电商运营统计 Demo

```bash
cd ecom-ops-demo
mvn clean package
spark-submit --master local[*] \
  --class EcomOpsDemo \
  target/ecom-ops-demo-1.0-SNAPSHOT.jar \
  data
```

程序会输出：

- 订单总数与有效订单数；
- 商品销售额 TOP5 和品类销售额；
- 用户购买商品去重记录；
- 各省份下单量；
- PV、UV、行为类型分布；
- 有效销售额、订单数和平均客单价。

## 说明

这两个项目是学习 Spark RDD 阶段的课程练习。后续更完整的 Spark SQL 数据清洗、留存和转化指标项目，见 `ecommerce-behavior-analysis` 仓库。
