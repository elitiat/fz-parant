// com/fatezeus/admin/AdminApplication.java
package com.fatezeus.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.fatezeus.data.mapper") // 扫描 Mapper 接口
@ComponentScan(basePackages = {"com.fatezeus.common", "com.fatezeus.service", "com.fatezeus.admin"})
public class AdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);
    }
}