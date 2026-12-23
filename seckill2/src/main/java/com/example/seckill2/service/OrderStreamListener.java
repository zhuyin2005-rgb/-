package com.example.seckill2.service;

import com.example.seckill2.entity.VoucherOrder;
import com.example.seckill2.mapper.VoucherOrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.stream.StreamListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderStreamListener implements StreamListener<String, MapRecord<String, String, String>> {
    private final VoucherOrderMapper voucherOrderMapper;

    @Override
    public void onMessage(MapRecord<String, String, String> record){
        var body = record.getValue();

        Long userId = Long.valueOf(body.get("userId"));
        Long voucherId = Long.valueOf(body.get("voucherId"));
        Long orderId = Long.valueOf(body.get("orderId"));

        VoucherOrder order = new VoucherOrder();
        order.setId(orderId);
        order.setUserId(userId);
        order.setVoucherId(voucherId);
        voucherOrderMapper.insert(order);
    }
}
