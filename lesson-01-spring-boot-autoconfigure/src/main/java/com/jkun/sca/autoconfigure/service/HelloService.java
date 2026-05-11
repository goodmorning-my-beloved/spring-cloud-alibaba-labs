package com.jkun.sca.autoconfigure.service;

import com.jkun.sca.common.DemoClock;

import java.util.Map;

public class HelloService {

    private final String prefix;

    public HelloService(String prefix) {
        this.prefix = prefix;
    }

    public Map<String, Object> hello(String name) {
        return Map.of(
                "message", prefix + ", " + name,
                "time", DemoClock.now(),
                "createdBy", "HelloStarterAutoConfiguration"
        );
    }
}
