package com.wenxi.controller;

import com.wenxi.anno.MyAnnotation4Swagger;
import com.wenxi.entity.MyEntity;
import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.annotations.ApiIgnore;

@RestController
@RequestMapping("/swagger")
@Api(tags = {"swagger接口文档","接口文档"}) // 接口文档的标签，写几个标签，就会在文档中显示几个标签
public class MyController {
    @ApiIgnore
    @GetMapping("/get")
    public String get(String a, String b) {
        return "get";
    }

    @PostMapping("/post")
    @ApiOperation(value = "post接口,执行数据新增操作", notes = "接口描述")    // 接口文档中接口的描述
    public String post(
            // 在参数上对参数进行描述
            @ApiParam(name="a参数名称", value = "a参数描述", required = true) String a,
            String b) {
        return "post";
    }

    @GetMapping("/test")
    // 在方法上对单个参数描述
    // @ApiImplicitParam(name = "m参数名称", value = "m参数描述", required = true, paramType = "query")
    // 在方法上对多个参数描述
    @ApiImplicitParams(value =  {
        @ApiImplicitParam(name = "m参数名称", value = "m参数描述", required = true, paramType = "query"),
        @ApiImplicitParam(name = "n参数名称", value = "n参数描述", required = false, paramType = "query")
    })
    public String test(String m, String n) {
        return "get";
    }

    @MyAnnotation4Swagger
    @RequestMapping("/req")
    public String req() {
        return "req";
    }

    @RequestMapping("/entity")
    public MyEntity getEntity() {
        MyEntity entity = new MyEntity();
        entity.setId("1");
        entity.setName("wenxi");
        entity.setPassword("<PASSWORD>");
        return entity;
    }
}
