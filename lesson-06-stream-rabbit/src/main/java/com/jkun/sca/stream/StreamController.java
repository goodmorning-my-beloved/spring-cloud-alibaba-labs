package com.jkun.sca.stream;

import com.jkun.sca.common.ApiResult;
import com.jkun.sca.common.DemoClock;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StreamController {

    private final StreamBridge streamBridge;

    public StreamController(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @PostMapping("/stream/send")
    public ApiResult<Map<String, Object>> send(@RequestParam(defaultValue = "hello stream") String text) {
        String payload = text + " @ " + DemoClock.now();
        boolean sent = streamBridge.send("demo-out-0",
                MessageBuilder.withPayload(payload)
                        .setHeader("x-demo-source", "lesson-06")
                        .build());
        return ApiResult.ok(Map.of(
                "sent", sent,
                "binding", "demo-out-0",
                "destination", "sca-demo-topic",
                "payload", payload
        ));
    }
}
