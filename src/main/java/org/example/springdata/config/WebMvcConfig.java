package org.example.springdata.config;

import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.boot.autoconfigure.web.ResourceProperties;
import org.springframework.boot.autoconfigure.web.servlet.DispatcherServletPath;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcProperties;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import org.springframework.beans.factory.annotation.*;

/**
 * @Author：方德松
 * @Package：org.example.springdata.config
 * @Project：Springdata
 * @name：WebMvcConfig
 * @Date：2024/12/16 13:00
 * @Filename：WebMvcConfig
 */
@Configuration
public class WebMvcConfig extends WebMvcConfigurationSupport {

    /**
     /static/images/** 的请求映射到 upload.dir，
     从而允许用户通过 URL 访问上传的图片
    */

    @Value("${upload.file}")
    private String uploadDir;
    @Value("${load.file}")
    private String loadDir;

    @Value("${uploadFile.file}")
    private String fileUpLoadDir;
    @Value("${loadFile.file}")
    private String fileLoadDir;


    /**
     * 配置静态资源
     * @param registry
     */
    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**").addResourceLocations("classpath:/resources/"
                ,"classpath:/static/","classpath:/templates/", "classpath:/public/");
        registry.addResourceHandler(fileLoadDir+"**").addResourceLocations("file:/"+fileUpLoadDir);
        registry.addResourceHandler(loadDir+"**").addResourceLocations("file:/"+uploadDir);
        registry.addResourceHandler("/static/VideoAndAudio/**").addResourceLocations("file:/"+"E:/video/");
        registry.addResourceHandler("/static/images/**").addResourceLocations("file:/"+"E:/img/");
        super.addResourceHandlers(registry);
    }
}
