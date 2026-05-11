package com.jkun.sca.seata;

import com.jkun.sca.common.ApiResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/seata/order")
    public ApiResult<Map<String, Object>> createOrder(
            @RequestParam(defaultValue = "u1001") String userId,
            @RequestParam(defaultValue = "30") int amount,
            @RequestParam(defaultValue = "false") boolean fail) {
        return ApiResult.ok(orderService.createOrder(userId, amount, fail));
    }
}
