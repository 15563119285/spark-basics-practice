# EcomOpsDemo

## IDEA 运行

1. 用 IDEA 打开本工程根目录，等待 Maven 依赖下载。
2. 安装 Scala 插件，Project SDK 选择 JDK 1.8，Scala SDK 选择 2.13.11。
3. 打开 `src/main/scala/EcomOpsDemo.scala`，运行 `EcomOpsDemo`。
4. 默认读取工程下的 `data` 目录；也可以在程序参数中传入其他数据目录。

## 数据目录

```text
data/
├── orders.csv
├── products.csv
├── users.csv
└── user_behavior.csv
```

## 打包

```bash
mvn clean package
```

生成的 jar 中主类为 `EcomOpsDemo`。

## 提交到 Spark 3.1.1 集群

当前工程按课程文档使用 Spark 3.3.0、Scala 2.13.11。若提交到 Spark 3.1.1 集群，需要将 Scala 改为 2.12.x、Spark 改为 3.1.1，并将 `spark-core`、`hadoop-client` 改为 `provided`。
