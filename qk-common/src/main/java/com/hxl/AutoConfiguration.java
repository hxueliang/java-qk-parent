package com.hxl;

import com.hxl.utils.AliProperties;
import com.hxl.utils.OSSUtils;
import org.springframework.context.annotation.Bean;


/*
    假设qk-common需要提供给第三方使用，
    第三方的的包名不是com.hxl，
    @Bean把qk-common提供的bean自动注入到第三的ioc容器中，
    第三方可以直接@Autowired使用

    同时在
    src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
    文件中写上com.hxl.AutoConfiguration
 */
public class AutoConfiguration {
    @Bean // 将返回值的bean放到ioc容器中
    public AliProperties aliProperties() {
        return new AliProperties();
    }

    @Bean // 将返回值的bean放到ioc容器中
    public OSSUtils ossUtils() {
        return new OSSUtils();
    }
}
