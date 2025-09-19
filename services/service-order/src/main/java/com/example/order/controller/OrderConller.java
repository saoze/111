package com.example.order.controller;


import com.example.order.bean.Order;
import com.example.order.properties.OrderProperties;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/*@RefreshScope//自动刷新nacos配置中心的配置*/
@RestController
public class OrderConller {

    @Autowired
    private OrderService orderService;
/*
    ///测试nacos配置中心
    @Value("${order.timeout}")//获取nacos配置中心配置
    String orderTimeout;
    @Value("${order.auto-confirm}")
    String orderAutoComfirm;*/
    //
    @Autowired
    private OrderProperties orderProperties;
    @GetMapping("/config")
    public String config(){
        return "timeout:"+orderProperties.getTimeout()+" "+"auto-comfirm:"+orderProperties.getAutoConfirm();
    }

    //创建订单
    @GetMapping("/create")
    public Order createOrder(@RequestParam("productId") Long productId,
                             @RequestParam("userId") Long userId)
    {
        Order order = orderService.createOrder(productId,userId);
        return order;
    }
}
