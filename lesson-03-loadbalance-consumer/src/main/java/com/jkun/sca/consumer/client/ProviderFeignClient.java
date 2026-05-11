package com.jkun.sca.consumer.client;

import com.jkun.sca.common.ApiResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "sca-provider", path = "/provider")
public interface ProviderFeignClient {

    @GetMapping("/hello")
    ApiResult<Map<String, Object>> hello(@RequestParam("name") String name);
}
