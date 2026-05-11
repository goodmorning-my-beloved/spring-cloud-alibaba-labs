package com.jkun.sca.consumer.web;

import com.jkun.sca.common.ApiResult;
import com.jkun.sca.consumer.client.ProviderFeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
public class ConsumerController {

    private final RestTemplate restTemplate;
    private final ProviderFeignClient providerFeignClient;

    public ConsumerController(RestTemplate restTemplate, ProviderFeignClient providerFeignClient) {
        this.restTemplate = restTemplate;
        this.providerFeignClient = providerFeignClient;
    }

    @GetMapping("/consumer/rest")
    public ApiResult<String> rest(@RequestParam(defaultValue = "RestTemplate") String name) {
        String body = restTemplate.getForObject(
                "http://sca-provider/provider/hello?name={name}",
                String.class,
                name
        );
        return ApiResult.ok(body);
    }

    @GetMapping("/consumer/feign")
    public ApiResult<Map<String, Object>> feign(@RequestParam(defaultValue = "OpenFeign") String name) {
        return providerFeignClient.hello(name);
    }
}
