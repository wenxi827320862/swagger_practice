package com.wenxi.config;

import com.google.common.base.Predicates;
import com.wenxi.anno.MyAnnotation4Swagger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
public class SwaggerConfig {

    /**
     * 创建Docket类型的对象，并使用Spring容器管理
     * Docket是Swagger中的全局配置对象
     * @return
     */
    @Bean
    public Docket docket() {
        // 创建Docket对象
        Docket docket = new Docket(DocumentationType.SWAGGER_2);

        // 创建ApiInfo对象，配置文档信息
        ApiInfo apiInfo = new ApiInfoBuilder()
                .contact(new Contact(
                        "wenxi",                      // 文档发布者
                        "https://github.com/wenxibest",     // 文档发布者网址
                        "wenxi@wenxi.com"))                 // 文档发布者邮箱
                .title("SpringBoot使用Swagger2接口文档")      // 文档标题
                .description("Swagger2接口文档")             // 文档描述
                .version("1.0")                            // 文档版本号
                .build();

        // 配置docket对象
        docket.apiInfo(apiInfo);

        docket.select() // 获取ApiSelectorBuilder对象，用于构建接口选择规则
                .apis(
                        Predicates.not( // 排除掉所有使用MyAnnotation4Swagger注解的接口
                                RequestHandlerSelectors.withMethodAnnotation(MyAnnotation4Swagger.class)
                        )
                )
                .apis(RequestHandlerSelectors.basePackage("com.wenxi.controller")) // 设定扫描包的规则
                .paths(
                        Predicates.or(  // 用or连接多个路径（RequestMapping）规则
                                PathSelectors.regex("/swagger/.*"),  // 正则匹配接口路径，便于不同模块的接口管理
                                PathSelectors.regex("/swagger1/.*"),
                                PathSelectors.regex("/.*")  // 匹配所有路径（不推荐）
                        )
                )
                .build();   // 构建ApiSelectorBuilder对象
        return docket;
    }
}
