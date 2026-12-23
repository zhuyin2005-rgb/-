package com.example.seckill2.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Voucher {
    private Long id;
    private Long stock;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
