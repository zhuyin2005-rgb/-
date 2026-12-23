package com.example.seckill2.service;

import com.example.seckill2.entity.Voucher;
import com.example.seckill2.mapper.VoucherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class VoucherService {
    @Autowired
    private VoucherMapper voucherMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private static final DefaultRedisScript<Long> SECKILL_SCRIPT;

    static {
        SECKILL_SCRIPT = new DefaultRedisScript<>();
        SECKILL_SCRIPT.setLocation(new ClassPathResource("lua/seckill2.lua"));
        SECKILL_SCRIPT.setResultType(Long.class);
    }

    public void warm(Long voucherId){
        Voucher v = voucherMapper.selectById(voucherId);
        if(v == null) return;
        stringRedisTemplate.opsForValue().set(
                "seckill2:stock:" + voucherId, String.valueOf(v.getStock())
        );
    }

    public String Seckill2(Long voucherId, Long userId){
        List<String> key = Arrays.asList(
                "seckill2:stock:" + voucherId,
                "seckill2:order:user:" + userId
        );

        long orderId = System.currentTimeMillis() * 1000 + ThreadLocalRandom.current().nextInt(1000);

        Long r = stringRedisTemplate.execute(
                SECKILL_SCRIPT,
                key,
                String.valueOf(voucherId),String.valueOf(userId),String.valueOf(orderId)
        );

        if(r == 0) return "库存不足";
        if(r == 1) return "您已重复购买, 请勿重复下单";
        if(r == 2) return "下单成功";

        return "下单操作成功";
    }
}
