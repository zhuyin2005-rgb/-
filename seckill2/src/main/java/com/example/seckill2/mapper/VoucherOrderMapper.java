package com.example.seckill2.mapper;

import com.example.seckill2.entity.VoucherOrder;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface VoucherOrderMapper {
    @Insert("insert into voucher_order (orderId, voucherId, userId) values (#{orderId},#{voucherId},#{userId})")
    void insert(VoucherOrder order);
}
