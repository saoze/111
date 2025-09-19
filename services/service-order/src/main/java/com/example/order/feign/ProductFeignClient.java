package com.example.order.feign;

import com.example.order.fallback.ProductFeignFallback;
import com.example.product.bean.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//自动连上对应的注册中心和实现负载均衡
@FeignClient(value = "service-product",fallback = ProductFeignFallback.class)
public interface ProductFeignClient {

    /**
     * mvc注解两套逻辑
     * 1.标注在feignClient：发送请求
     * 2.标注在controller：接收请求
     */
    @GetMapping("/product/{id}")
    Product getProductById(@PathVariable("id") Long id);
}
