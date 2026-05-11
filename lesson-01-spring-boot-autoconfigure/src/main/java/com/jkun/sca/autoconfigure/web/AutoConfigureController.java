package com.jkun.sca.autoconfigure.web;

import com.jkun.sca.autoconfigure.service.HelloService;
import com.jkun.sca.common.ApiResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AutoConfigureController {

    private final HelloService helloService;

    public AutoConfigureController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/auto/hello")
    public ApiResult<Map<String, Object>> hello(@RequestParam(defaultValue = "Spring Boot") String name) {
        return ApiResult.ok(helloService.hello(name));
    }
}
