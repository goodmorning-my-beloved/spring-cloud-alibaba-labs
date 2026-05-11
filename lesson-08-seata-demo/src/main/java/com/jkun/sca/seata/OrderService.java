package com.jkun.sca.seata;

import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class OrderService {

    private final JdbcTemplate jdbcTemplate;

    public OrderService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GlobalTransactional(name = "create-demo-order", rollbackFor = Exception.class)
    public Map<String, Object> createOrder(String userId, int amount, boolean fail) {
        String orderId = UUID.randomUUID().toString();
        jdbcTemplate.update(
                "insert into demo_order(id, user_id, amount, status) values (?, ?, ?, ?)",
                orderId, userId, amount, "CREATED"
        );
        jdbcTemplate.update(
                "update demo_account set balance = balance - ? where user_id = ?",
                amount, userId
        );
        if (fail) {
            throw new IllegalStateException("manual failure, observe Seata rollback");
        }
        Integer balance = jdbcTemplate.queryForObject(
                "select balance from demo_account where user_id = ?",
                Integer.class,
                userId
        );
        return Map.of(
                "orderId", orderId,
                "userId", userId,
                "amount", amount,
                "balance", balance == null ? 0 : balance
        );
    }
}
