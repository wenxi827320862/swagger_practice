package com.wenxi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @EnableSwagger2注解是Springfox提供的一个注解，用于开启swagger2功能
 * 默认情况下，swagger2会自动扫描当前项目下的所有接口，并生成对应的文档。
 */
@EnableSwagger2
@SpringBootApplication
public class MyApp {
    public static void main(String[] args) {
        SpringApplication.run(MyApp.class, args);
    }
}