package com.example.product;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
public class DiscoveryTest {

    @Resource
    private DiscoveryClient discoveryClient;//Spring Cloud 提供的服务发现客户端接口，用于从注册中心（如Nacos、Eureka）获取服务信息。

    @Test
    void discoveryClientTest(){
        for(String services: discoveryClient.getServices()){
            System.out.println("services="+services);
            //获取ip和端口号
            List<ServiceInstance> instances=discoveryClient.getInstances(services);
            for(ServiceInstance instance:instances){
                System.out.println("ip:"+instance.getHost()+" "+"host"+instance.getPort());
            }
        }
    }
}
