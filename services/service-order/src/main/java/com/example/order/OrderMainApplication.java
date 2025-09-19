package com.example.order;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.listener.Listener;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@EnableFeignClients(basePackages = "com.example.order.feign")
@SpringBootApplication
public class OrderMainApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderMainApplication.class, args);
    }

    /// 监听nacos配置文件变化
    @Bean
    ApplicationRunner runner(NacosConfigManager nacosConfigManager) {
        return args -> {
            // 1. 获取 Nacos 的配置服务实例
            ConfigService configService = nacosConfigManager.getConfigService();

            // 2. 添加一个监听器，监听指定配置文件的变更
            configService.addListener(
                    "service-order.properties", // 配置文件名（Data ID）
                    "DEFAULT_GROUP",// 配置分组（Group）
                    new Listener(){// 自定义监听器
                        @Override
                        public Executor getExecutor() { // 3. 为监听器提供一个线程池（避免阻塞主线程）
                            return Executors.newFixedThreadPool(4);
                        }
                        @Override
                        public void receiveConfigInfo(String configInfo) {
                            // 4. 当配置发生变化时，触发此回调
                            System.out.println("变化配置信息："+configInfo);
                        }
                    });
            System.out.println("-------------------------------");
        };
    }
}
