# Spring Cloud Alibaba Labs

这个仓库是给 Java 后端快速补 Spring Cloud Alibaba 体系用的。目标不是堆复杂业务，而是把高频技术点拆成能运行、能调试、能讲清楚的最小 demo。

## 学习路线

```text
spring
  spring boot
    自动装配原理
  spring cloud
    nacos 注册中心与配置中心
    loadbalancer + openfeign 服务调用
    sentinel 限流、降级、熔断入口
    redisson 分布式锁
    spring-cloud-stream 消息抽象
    gateway 网关路由
    seata 分布式事务
  dubbo
    zookeeper 注册中心
  zookeeper
    curator 分布式锁
```

## 模块说明

| 模块 | 端口 | 主题 | 你应该重点看 |
|---|---:|---|---|
| `lesson-01-spring-boot-autoconfigure` | 18080 | Spring Boot 自动装配 | `AutoConfiguration.imports`、`@ConditionalOnProperty`、`@ConfigurationProperties` |
| `lesson-02-nacos-provider` | 18081 | Nacos 注册与配置 | 服务注册、配置导入、配置覆盖 |
| `lesson-03-loadbalance-consumer` | 18082 | LoadBalancer + OpenFeign | `@LoadBalanced RestTemplate`、`@FeignClient` |
| `lesson-04-sentinel-demo` | 18084 | Sentinel | `@SentinelResource`、blockHandler、fallback |
| `lesson-05-redisson-lock` | 18085 | Redisson | `RLock`、tryLock、watchdog 思路 |
| `lesson-06-stream-rabbit` | 18086 | Spring Cloud Stream | binder、binding、StreamBridge |
| `lesson-07-gateway-demo` | 18087 | Gateway | `lb://`、Path predicate、StripPrefix filter |
| `lesson-08-seata-demo` | 18088 | Seata | `@GlobalTransactional`、事务组、TC/TM/RM |
| `dubbo-api` | - | Dubbo API 包 | RPC 接口契约独立 |
| `lesson-09-dubbo-provider` | 18089 | Dubbo provider | `@DubboService`、Zookeeper registry |
| `lesson-10-dubbo-consumer` | 18090 | Dubbo consumer | `@DubboReference` |
| `lesson-11-zookeeper-lock` | 18091 | Zookeeper 锁 | Curator `InterProcessMutex` |

## 快速开始

需要 JDK 17、Maven 3.9+、Docker。

```bash
cd /Users/chenzhenkun/IdeaProjects/spring-cloud-alibaba-labs
./scripts/start-infra.sh
mvn -DskipTests clean package
```

单独启动一个 lesson：

```bash
mvn -pl lesson-01-spring-boot-autoconfigure spring-boot:run
curl 'http://localhost:18080/auto/hello?name=jkun'
```

启动 Nacos provider + consumer：

```bash
mvn -pl lesson-02-nacos-provider spring-boot:run
mvn -pl lesson-03-loadbalance-consumer spring-boot:run
curl 'http://localhost:18082/consumer/feign?name=cloud'
curl 'http://localhost:18082/consumer/rest?name=loadbalancer'
```

## 中间件入口

| 组件 | 地址 | 默认账号 |
|---|---|---|
| Nacos | http://localhost:8848/nacos | nacos / nacos |
| Sentinel Dashboard | http://localhost:8858 | sentinel / sentinel |
| RabbitMQ Management | http://localhost:15672 | guest / guest |
| Seata Console | http://localhost:7091 | seata / seata |

## 文档

- [学习路线和分类](docs/00-learning-roadmap.md)
- [高频面试讲法](docs/01-interview-cheatsheet.md)
- [运行手册](docs/02-runbook.md)

## 版本选择

本仓库使用 Java 17、Spring Boot `3.2.8`、Spring Cloud `2023.0.3`、Spring Cloud Alibaba `2023.0.3.3`。选择这一组版本是为了兼顾新版本语法、资料覆盖度和 Spring Cloud Alibaba 2023 线的稳定性。

参考资料：

- Spring Cloud Alibaba releases: https://github.com/alibaba/spring-cloud-alibaba/releases
- Spring Cloud official project page: https://spring.io/projects/spring-cloud
- Spring Cloud Stream reference: https://docs.spring.io/spring-cloud-stream/reference/
- Apache Dubbo docs: https://dubbo.apache.org/
- Apache Seata docs: https://seata.apache.org/
