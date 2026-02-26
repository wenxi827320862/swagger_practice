package com.wenxi.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Objects;

/**
 * ApiModel注解用于描述实体类
 * 当这个实体类如果成为任何一个生成api文档的方法的返回值时，此注解被解析
 */
@ApiModel(value = "用户实体类", description = "用户实体类描述")
public class MyEntity implements Serializable {
    @ApiModelProperty(value = "主键", name = "主键(id)", required = true,example = "1", dataType = "String",hidden = false)
    private String id;
    private String name;
    private String password;

    public MyEntity() {
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        MyEntity myEntity = (MyEntity) object;
        return Objects.equals(id, myEntity.id) && Objects.equals(name, myEntity.name) && Objects.equals(password, myEntity.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, password);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
