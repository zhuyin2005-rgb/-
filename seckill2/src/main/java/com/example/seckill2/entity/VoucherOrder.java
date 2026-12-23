package com.example.seckill2.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class VoucherOrder {
    private Long id;
    private Long voucherId;
    private Long userId;
    private Long orderId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
