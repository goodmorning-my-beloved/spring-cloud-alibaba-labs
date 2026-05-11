package com.jkun.sca.autoconfigure.autoconfig;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "lesson.hello")
public record HelloStarterProperties(boolean enabled, String prefix) {

    public HelloStarterProperties {
        if (prefix == null || prefix.isBlank()) {
            prefix = "hello from auto configuration";
        }
    }
}
