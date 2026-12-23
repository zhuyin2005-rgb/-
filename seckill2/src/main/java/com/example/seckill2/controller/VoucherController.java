package com.example.seckill2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.seckill2.service.VoucherService;

@RestController
@RequestMapping("/voucher")
public class VoucherController {
    @Autowired
    private VoucherService voucherService;

    @PostMapping("/seckill2/{voucherId}")
    public String seckill2(
            @PathVariable Long voucherId,
            @RequestParam(defaultValue = "1") Long userId
    ){
        return voucherService.Seckill2(voucherId,userId);
    }

    @PostMapping("/warm/{voucherId}")
    public String warm(@PathVariable Long voucherId){
        voucherService.warm(voucherId);
        return "预热成功";
    }
}
