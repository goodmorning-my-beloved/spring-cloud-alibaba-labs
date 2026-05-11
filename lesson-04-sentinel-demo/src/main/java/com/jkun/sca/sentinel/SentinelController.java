package com.jkun.sca.sentinel;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.jkun.sca.common.ApiResult;
import com.jkun.sca.common.DemoClock;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SentinelController {

    @GetMapping("/sentinel/hello")
    @SentinelResource(value = "sentinelHello", blockHandler = "blockHello", fallback = "fallbackHello")
    public ApiResult<Map<String, Object>> hello(@RequestParam(defaultValue = "false") boolean error) {
        if (error) {
            throw new IllegalStateException("business exception for fallback demo");
        }
        return ApiResult.ok(Map.of(
                "resource", "sentinelHello",
                "hint", "add a QPS rule in Sentinel dashboard, then refresh this endpoint",
                "time", DemoClock.now()
        ));
    }

    public ApiResult<Map<String, Object>> blockHello(boolean error, BlockException exception) {
        return ApiResult.ok(Map.of(
                "blocked", true,
                "reason", exception.getClass().getSimpleName()
        ));
    }

    public ApiResult<Map<String, Object>> fallbackHello(boolean error, Throwable throwable) {
        return ApiResult.ok(Map.of(
                "fallback", true,
                "reason", throwable.getClass().getSimpleName()
        ));
    }
}
