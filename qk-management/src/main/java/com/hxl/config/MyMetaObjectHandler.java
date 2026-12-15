package com.hxl.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// java example
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("开始插入填充...");
        // 方式一：只有当设置的属性为null或者不合法才会自动填充
        // this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        // this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());

        // 方式二：常用，不管前端是否设置值，都会使用我们设置的值来填充
        // if (metaObject.hasGetter("createTime") && metaObject.hasGetter("createTime")) {
        //     metaObject.setValue("createTime", LocalDateTime.now());
        // }
        // if (metaObject.hasGetter("updateTime") && metaObject.hasGetter("updateTime")) {
        //     metaObject.setValue("updateTime", LocalDateTime.now());
        // }

        // 方式三：常用，简化方式二的if写法
        this.setFieldValByName("createTime", LocalDateTime.now(), metaObject);
        this.setFieldValByName("updateTime", LocalDateTime.now(), metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("开始更新填充...");
        // this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        // if (metaObject.hasGetter("updateTime") && metaObject.hasGetter("updateTime")) {
        //     metaObject.setValue("updateTime", LocalDateTime.now());
        // }
        this.setFieldValByName("updateTime", LocalDateTime.now(), metaObject);
    }
}