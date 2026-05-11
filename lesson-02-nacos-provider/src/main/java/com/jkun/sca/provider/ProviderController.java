package com.jkun.sca.provider;

import com.jkun.sca.common.ApiResult;
import com.jkun.sca.common.DemoClock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ProviderController {

    private final Environment environment;

    @Value("${lesson.message:local provider message}")
    private String lessonMessage;

    public ProviderController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/provider/hello")
    public ApiResult<Map<String, Object>> hello(@RequestParam(defaultValue = "nacos") String name) {
        return ApiResult.ok(Map.of(
                "service", environment.getProperty("spring.application.name"),
                "port", environment.getProperty("server.port"),
                "message", lessonMessage,
                "name", name,
                "time", DemoClock.now()
        ));
    }

    @GetMapping("/provider/config")
    public ApiResult<Map<String, Object>> config() {
        return ApiResult.ok(Map.of(
                "from", "Nacos Config if you publish sca-provider.yaml",
                "lesson.message", lessonMessage
        ));
    }
}
