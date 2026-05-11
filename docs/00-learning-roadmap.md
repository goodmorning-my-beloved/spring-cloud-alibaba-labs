# 学习路线和分类

## 1. Spring Boot 基础层

先看 `lesson-01-spring-boot-autoconfigure`。这个模块故意把自动装配做成最小闭环：

- `AutoConfiguration.imports` 负责告诉 Spring Boot 哪些自动配置类要进入候选列表。
- `@ConditionalOnProperty` 决定 Bean 是否生效。
- `@ConfigurationProperties` 把外部配置绑定成类型安全对象。
- `@ConditionalOnMissingBean` 让业务侧可以覆盖 starter 默认 Bean。

面试讲法：Spring Boot 自动装配不是魔法，本质是把候选配置类加载进容器，再通过条件注解决定是否真正注册 Bean。

## 2. Spring Cloud 服务治理层

按这个顺序跑：

1. `lesson-02-nacos-provider`
2. `lesson-03-loadbalance-consumer`
3. `lesson-07-gateway-demo`

这里覆盖了注册中心、配置中心、服务发现、客户端负载均衡、声明式 HTTP 调用、网关路由。

面试讲法：Nacos 解决服务实例和配置的动态管理，LoadBalancer 在消费端基于服务名选实例，Gateway 在入口层统一做路由、鉴权、限流和灰度。

## 3. 稳定性治理层

看 `lesson-04-sentinel-demo`。

Sentinel 的核心不是注解，而是资源模型。接口、方法、下游调用都可以抽象成资源，再对资源配置限流、熔断、热点参数等规则。

面试讲法：限流解决入口流量打爆问题，熔断解决下游故障扩散问题，降级解决用户体验兜底问题。

## 4. 分布式协调层

看两个模块：

- `lesson-05-redisson-lock`
- `lesson-11-zookeeper-lock`

Redisson 锁偏 Redis 生态，使用成本低，适合大多数业务互斥场景。Zookeeper 锁基于临时顺序节点，强一致语义更清晰，但运维成本更高。

面试讲法：分布式锁要讲清楚互斥、过期、续期、可重入、释放安全和异常恢复。

## 5. 消息与异步层

看 `lesson-06-stream-rabbit`。

Spring Cloud Stream 把业务代码和具体 MQ 隔离开。业务关注 input/output binding，底层可以切换 RabbitMQ、Kafka 等 binder。

面试讲法：Stream 适合团队统一消息模型，但高阶 MQ 能力仍要理解具体 broker，例如 RabbitMQ 的 exchange、queue、routing key，Kafka 的 topic、partition、consumer group。

## 6. 分布式事务层

看 `lesson-08-seata-demo`。

这个 lesson 用 H2 做最小可运行入口，重点是让你理解 `@GlobalTransactional`、事务组、TC/TM/RM 的关系。真实项目中通常会拆成 order/account/storage 多服务。

面试讲法：Seata AT 模式通过代理数据源记录 undo log，一阶段提交本地事务，二阶段由 TC 通知提交或回滚。

## 7. RPC 与注册中心层

看：

- `dubbo-api`
- `lesson-09-dubbo-provider`
- `lesson-10-dubbo-consumer`

Dubbo 的重点是接口契约、协议、注册中心、服务治理能力。Zookeeper 在这里作为服务注册发现中心。

面试讲法：OpenFeign 是 HTTP 声明式调用，Dubbo 是 RPC 调用体系。前者生态简单，后者在高性能服务治理上更专。
