package com.example.projectjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication      //注解,只有添加才能运行项目
public class ProjectJavaApplication {

    public static void main(String[] args) {
        //启动项目
        SpringApplication.run(ProjectJavaApplication.class, args);
    }
}
