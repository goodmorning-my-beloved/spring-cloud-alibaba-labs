package com.jkun.sca.autoconfigure.autoconfig;

import com.jkun.sca.autoconfigure.service.HelloService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(HelloStarterProperties.class)
@ConditionalOnProperty(prefix = "lesson.hello", name = "enabled", havingValue = "true", matchIfMissing = true)
public class HelloStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public HelloService helloService(HelloStarterProperties properties) {
        return new HelloService(properties.prefix());
    }
}
