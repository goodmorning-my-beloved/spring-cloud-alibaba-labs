package com.jkun.sca.redisson;

import com.jkun.sca.common.ApiResult;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class StockController {

    private final RedissonClient redissonClient;
    private final AtomicInteger stock = new AtomicInteger(20);

    public StockController(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    @PostMapping("/lock/deduct")
    public ApiResult<Map<String, Object>> deduct(@RequestParam(defaultValue = "1") int count) throws InterruptedException {
        RLock lock = redissonClient.getLock("demo:stock:lock");
        boolean locked = lock.tryLock(2, 8, TimeUnit.SECONDS);
        if (!locked) {
            return ApiResult.fail("busy, try again later");
        }
        try {
            if (stock.get() < count) {
                return ApiResult.fail("not enough stock, remain=" + stock.get());
            }
            int remain = stock.addAndGet(-count);
            return ApiResult.ok(Map.of(
                    "deduct", count,
                    "remain", remain,
                    "lock", "demo:stock:lock"
            ));
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
