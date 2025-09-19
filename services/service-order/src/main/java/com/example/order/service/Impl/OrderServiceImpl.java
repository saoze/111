package com.example.order.service.Impl;

import com.example.order.bean.Order;
import com.example.order.feign.ProductFeignClient;
import com.example.order.service.OrderService;
import com.example.product.bean.Product;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private LoadBalancerClient loadBalancerClient;
    @Autowired
    ProductFeignClient productFeignClient;


    public Order createOrder(Long productId, Long userId)
    {
        //基于注解完成负载均衡请求发送
        /*Product product =getProductFromLoadBalanceAnnotation(productId);*/

        //使用Feign完成远程调用
        Product product=productFeignClient.getProductById(productId);

        Order order = new Order();
        order.setId(1L);
        order.setUserId(userId);
        order.setNickName("张三");
        order.setAddress("上海");

        //远程调用获取商品数量
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        //远程调用获取商品信息
        order.setProducts(Arrays.asList(product));
        return order;
    }

    /// 封装远程调用方法，获取商品信息
    private Product getProductFromRemote(Long productId)
    {
        //1. 获取服务所在的ip+port（指定）
        List<ServiceInstance> instances =discoveryClient.getInstances("service-product");
        ServiceInstance instance = instances.get(0);
        //2.拼接远程url
        String url = "http://"+instance.getHost() +":" +instance.getPort() + "/product/" + productId;
        //3.调用
        log.info("url:{}",url);
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    /// 完成负载均衡请求发送
    private Product getProductFromLoadBalance(Long productId){
        //1. 获取服务所在的ip+port(轮询)
        ServiceInstance instance = loadBalancerClient.choose("service-product");
        //2.拼接远程url
        String url = "http://"+instance.getHost() +":" +instance.getPort() + "/product/" + productId;
        //3.调用
        log.info("url:{}",url);
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    /// 基于注解完成负载均衡请求发送
    private Product getProductFromLoadBalanceAnnotation(Long productId){

        String url = "http://service-product/product/" + productId;
        //3.调用
        log.info("url:{}",url);
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }
}
