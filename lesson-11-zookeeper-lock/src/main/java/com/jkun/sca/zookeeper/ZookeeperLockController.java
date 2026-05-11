package com.jkun.sca.zookeeper;

import com.jkun.sca.common.ApiResult;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.recipes.locks.InterProcessMutex;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class ZookeeperLockController {

    private final CuratorFramework curatorFramework;
    private final AtomicInteger stock = new AtomicInteger(20);

    public ZookeeperLockController(CuratorFramework curatorFramework) {
        this.curatorFramework = curatorFramework;
    }

    @PostMapping("/zk-lock/deduct")
    public ApiResult<Map<String, Object>> deduct(@RequestParam(defaultValue = "1") int count) throws Exception {
        InterProcessMutex lock = new InterProcessMutex(curatorFramework, "/locks/demo-stock");
        boolean acquired = lock.acquire(2, TimeUnit.SECONDS);
        if (!acquired) {
            return ApiResult.fail("zookeeper lock busy");
        }
        try {
            if (stock.get() < count) {
                return ApiResult.fail("not enough stock, remain=" + stock.get());
            }
            int remain = stock.addAndGet(-count);
            return ApiResult.ok(Map.of(
                    "deduct", count,
                    "remain", remain,
                    "lockPath", "/locks/demo-stock"
            ));
        } finally {
            lock.release();
        }
    }
}
