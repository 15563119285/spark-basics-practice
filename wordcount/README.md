# Spark WordCount

## 本地运行

1. 用 IntelliJ IDEA 打开本项目根目录，等待 Maven 依赖下载完成。
2. 安装 Scala 插件，并在 Project Structure 中选择 JDK 1.8 和 Scala SDK 2.13.11。
3. 运行 `com.spark.WordCount`。

默认读取 `data/words.txt`，也可以在程序参数中传入其他文件路径：

```text
data/words.txt
```

## 打包

```bash
mvn clean package
```

生成的 jar 位于：

```text
target/spark-wordcount-1.0-SNAPSHOT.jar
```

## 集群提交注意

当前工程按课程文档使用 Spark 3.3.0、Scala 2.13.11。若提交到已有的 Spark 3.1.1 集群，需要把 Scala 改为 2.12.x、Spark 改为 3.1.1，并将 `spark-core` 与 `hadoop-client` 设置为 `provided`。
