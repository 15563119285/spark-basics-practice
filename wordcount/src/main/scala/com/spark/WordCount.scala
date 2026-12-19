package com.spark

import org.apache.spark.rdd.RDD
import org.apache.spark.{SparkConf, SparkContext}

object WordCount {
  def main(args: Array[String]): Unit = {
    val conf = new SparkConf()
      .setAppName("WordCount")
      .setMaster("local[2]")

    val sc = new SparkContext(conf)

    try {
      val inputPath = if (args.nonEmpty) args(0) else "data/words.txt"

      val lineRDD: RDD[String] = sc.textFile(inputPath)
      val wordRDD: RDD[String] = lineRDD.flatMap(_.split(" "))
      val wordOneRDD: RDD[(String, Int)] = wordRDD.map((_, 1))
      val countRDD: RDD[(String, Int)] = wordOneRDD.reduceByKey(_ + _)

      countRDD.collect().foreach {
        case (word, count) => println(s"$word: $count")
      }
    } finally {
      sc.stop()
    }
  }
}
