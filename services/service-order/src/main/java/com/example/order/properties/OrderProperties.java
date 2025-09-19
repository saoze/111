package com.example.order.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "order")//属性批量绑定nacos配置中心
public class OrderProperties {

    String timeout;
    String autoConfirm;
}
