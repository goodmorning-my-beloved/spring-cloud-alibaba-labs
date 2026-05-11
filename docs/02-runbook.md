# 运行手册

## 0. 启动基础设施

```bash
./scripts/start-infra.sh
```

停止：

```bash
./scripts/stop-infra.sh
```

## 1. 自动装配

```bash
mvn -pl lesson-01-spring-boot-autoconfigure spring-boot:run
curl 'http://localhost:18080/auto/hello?name=jkun'
```

重点看：

- `lesson-01-spring-boot-autoconfigure/src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
- `HelloStarterAutoConfiguration`

## 2. Nacos + LoadBalancer + OpenFeign

分别开两个终端：

```bash
mvn -pl lesson-02-nacos-provider spring-boot:run
mvn -pl lesson-03-loadbalance-consumer spring-boot:run
```

请求：

```bash
curl 'http://localhost:18081/provider/hello?name=direct'
curl 'http://localhost:18082/consumer/rest?name=rest'
curl 'http://localhost:18082/consumer/feign?name=feign'
```

## 3. Sentinel

```bash
mvn -pl lesson-04-sentinel-demo spring-boot:run
curl 'http://localhost:18084/sentinel/hello'
curl 'http://localhost:18084/sentinel/hello?error=true'
```

访问 `http://localhost:8858`，对资源 `sentinelHello` 添加 QPS 规则，然后快速刷新接口。

## 4. Redisson

```bash
mvn -pl lesson-05-redisson-lock spring-boot:run
curl -X POST 'http://localhost:18085/lock/deduct?count=1'
```

多开几个终端并发请求，观察库存不会被扣成负数。

## 5. Spring Cloud Stream

```bash
mvn -pl lesson-06-stream-rabbit spring-boot:run
curl -X POST 'http://localhost:18086/stream/send?text=hello'
```

应用控制台会打印消费日志。RabbitMQ 管理台地址是 `http://localhost:15672`。

## 6. Gateway

先启动 Nacos、provider、gateway：

```bash
mvn -pl lesson-02-nacos-provider spring-boot:run
mvn -pl lesson-07-gateway-demo spring-boot:run
curl 'http://localhost:18087/api/provider/hello?name=gateway'
```

## 7. Seata

```bash
mvn -pl lesson-08-seata-demo spring-boot:run
curl -X POST 'http://localhost:18088/seata/order?userId=u1001&amount=30'
curl -X POST 'http://localhost:18088/seata/order?userId=u1001&amount=30&fail=true'
```

这个模块是压缩版教学 demo，真实项目建议拆成 order/account/storage 三个服务和独立数据库。

## 8. Dubbo + Zookeeper

分别开两个终端：

```bash
mvn -pl lesson-09-dubbo-provider spring-boot:run
mvn -pl lesson-10-dubbo-consumer spring-boot:run
curl 'http://localhost:18090/dubbo/hello?name=dubbo'
```

## 9. Curator Zookeeper 锁

```bash
mvn -pl lesson-11-zookeeper-lock spring-boot:run
curl -X POST 'http://localhost:18091/zk-lock/deduct?count=1'
```
