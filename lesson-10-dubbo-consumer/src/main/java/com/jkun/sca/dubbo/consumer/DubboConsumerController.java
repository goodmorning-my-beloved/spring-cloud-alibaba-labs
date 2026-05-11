package com.jkun.sca.dubbo.consumer;

import com.jkun.sca.common.ApiResult;
import com.jkun.sca.dubbo.api.GreetingRpcService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DubboConsumerController {

    @DubboReference(version = "1.0.0", check = false, timeout = 3000)
    private GreetingRpcService greetingRpcService;

    @GetMapping("/dubbo/hello")
    public ApiResult<Map<String, Object>> hello(@RequestParam(defaultValue = "zookeeper") String name) {
        return ApiResult.ok(Map.of(
                "protocol", "dubbo",
                "registry", "zookeeper",
                "response", greetingRpcService.sayHello(name)
        ));
    }
}
