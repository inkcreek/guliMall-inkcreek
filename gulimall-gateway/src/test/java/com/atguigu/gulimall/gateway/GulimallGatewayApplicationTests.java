package com.atguigu.gulimall.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/*
 * 开启服务注册,配置注册中心地址，配置服务名称
 */
@EnableDiscoveryClient
@SpringBootTest
class GulimallGatewayApplicationTests {

    @Test
    void contextLoads() {
    }

}
