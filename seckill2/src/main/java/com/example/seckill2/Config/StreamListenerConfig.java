package com.example.seckill2.Config;

import com.example.seckill2.service.OrderStreamListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;

import java.time.Duration;

//建监听器容器、绑定组和监听器、后台启动
@Configuration
public class StreamListenerConfig {

    @Bean
    public StreamMessageListenerContainer<String, MapRecord<String, String, String>>
    orderContainer(
            RedisConnectionFactory factory, OrderStreamListener listener){
        var options =
                StreamMessageListenerContainer.StreamMessageListenerContainerOptions
                        .<String, MapRecord<String, String, String>>builder()
                        .pollTimeout(Duration.ofSeconds(2)) //无消息时阻塞等待2秒, 避免CPU空转
                        .build();

        var container = StreamMessageListenerContainer.create(factory, options);

        //绑定消费者组、消费者名称、监听器
        container.receiveAutoAck(
                Consumer.from("order-workers", "worker-1"),
                StreamOffset.create(StreamInitConfig.STREAM_KEY, ReadOffset.lastConsumed()),
                listener
        );

        container.start();
        return container;
    }
}
