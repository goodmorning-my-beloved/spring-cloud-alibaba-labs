package com.jkun.sca.dubbo.provider;

import com.jkun.sca.dubbo.api.GreetingRpcService;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService(version = "1.0.0")
public class GreetingRpcServiceImpl implements GreetingRpcService {

    @Override
    public String sayHello(String name) {
        return "Dubbo provider says hello, " + name;
    }
}
