package com.example.order.fallback;

import com.example.order.feign.ProductFeignClient;
import com.example.product.bean.Product;
import org.springframework.stereotype.Component;

//兜底数据回调
@Component
public class ProductFeignFallback implements ProductFeignClient {
    public Product getProductById(Long id) {
        Product product = new Product();
        product.setId(-1L);
        product.setPname("查询商品信息失败");
        return product;
    }
}
