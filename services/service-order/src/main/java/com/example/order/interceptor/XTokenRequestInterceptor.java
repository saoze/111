package com.example.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class XTokenRequestInterceptor implements RequestInterceptor {
    /**
     * 请求拦截
     * @param template
     */
    @Override
    public void apply(RequestTemplate template) {
        System.out.println("请求拦截");
        template.header("X-Token", UUID.randomUUID().toString());
    }
}
