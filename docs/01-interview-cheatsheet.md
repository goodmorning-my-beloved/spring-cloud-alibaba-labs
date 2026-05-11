# 高频面试讲法

## Spring Boot 自动装配

一句话：Spring Boot 根据 classpath、配置项和条件注解自动注册 Bean。

追问点：

- `AutoConfiguration.imports` 是 Boot 3 的自动配置入口。
- `@ConditionalOnClass` 判断依赖是否存在。
- `@ConditionalOnMissingBean` 给用户覆盖默认实现的机会。
- starter 通常由 autoconfigure 模块和 starter 依赖聚合模块组成。

## Nacos

一句话：Nacos 同时承担注册中心和配置中心。

追问点：

- 服务注册是应用启动后上报实例，消费者通过服务名拉取实例列表。
- 配置中心可以按 dataId、group、namespace 隔离。
- 生产环境会区分 dev/test/prod namespace。
- 配置变更要考虑灰度、回滚和敏感配置安全。

## LoadBalancer + OpenFeign

一句话：OpenFeign 负责把接口声明变成 HTTP 调用，LoadBalancer 负责从服务实例列表中选一个实例。

追问点：

- `lb://service-name` 或 `@FeignClient(name = "...")` 的服务名会触发服务发现。
- 负载均衡发生在客户端，不是 Nginx 那种集中式转发。
- 要配置超时、重试、熔断和日志级别。

## Sentinel

一句话：Sentinel 以资源为核心做限流、熔断和降级。

追问点：

- blockHandler 处理限流、熔断等 Sentinel 规则触发。
- fallback 处理业务异常。
- 热点参数限流适合用户 ID、商品 ID 这类局部热点。
- 规则要持久化到 Nacos、Apollo 或文件，否则 dashboard 配置重启会丢。

## Redisson 分布式锁

一句话：Redisson 在 Redis 锁之上封装了可重入、续期、等待时间等工程能力。

追问点：

- 加锁要设置等待时间和租约时间。
- 解锁前要判断当前线程是否持有锁。
- watchdog 会给未指定 leaseTime 的锁自动续期。
- 业务幂等不能完全依赖锁，锁失败、超时和重试都要考虑。

## Spring Cloud Stream

一句话：Stream 通过 binder 屏蔽 MQ 差异，让业务围绕 binding 编程。

追问点：

- input/output binding 映射到底层 topic/exchange/queue。
- consumer group 决定广播还是竞争消费。
- 可靠投递仍要看具体 broker 的确认机制。
- 复杂场景不能只会 Stream，要懂 RabbitMQ 或 Kafka 本身。

## Gateway

一句话：Gateway 是系统入口，负责路由、过滤、鉴权、限流、灰度等横切逻辑。

追问点：

- Predicate 决定请求是否匹配路由。
- Filter 对请求或响应做加工。
- `lb://` 会结合服务发现和负载均衡。
- 网关不适合承载重业务逻辑。

## Seata

一句话：Seata 通过 TC 统一协调多个本地事务。

追问点：

- TC 是事务协调者，TM 发起全局事务，RM 管理分支事务。
- AT 模式依赖 undo log。
- 一阶段本地提交，二阶段全局提交或反向补偿回滚。
- 高并发核心链路要评估事务粒度和锁冲突。

## Dubbo + Zookeeper

一句话：Dubbo 是 RPC 服务治理框架，Zookeeper 可以作为注册中心。

追问点：

- API 包要独立，provider 和 consumer 都依赖同一个接口契约。
- provider 暴露服务，consumer 引用远程服务。
- Zookeeper 保存服务地址和订阅关系。
- Dubbo 和 Feign 的差异可以从协议、性能、治理能力、生态成本讲。
