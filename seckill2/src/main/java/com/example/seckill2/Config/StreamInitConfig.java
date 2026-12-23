package com.example.seckill2.Config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StreamInitConfig {
    private final StringRedisTemplate stringRedisTemplate;

    public static final String STREAM_KEY = "stream.orders";
    public static final String GROUP = "order-workers";

    @PostConstruct
    public void GruopInit(){
        try{
            stringRedisTemplate.opsForStream().createGroup(STREAM_KEY, ReadOffset.from("0"),GROUP);
        } catch(Exception e){
            //组已抛出BUSYGROUP,忽略
        }
    }
}
