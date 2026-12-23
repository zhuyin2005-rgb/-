package com.example.seckill2.mapper;

import com.example.seckill2.entity.Voucher;
import com.example.seckill2.entity.VoucherOrder;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface VoucherMapper {
    @Select("select * from seckill2.voucher2 where id = #{voucherId}")
    Voucher selectById(Long voucherId);
}
