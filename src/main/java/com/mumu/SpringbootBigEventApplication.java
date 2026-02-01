package com.mumu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@MapperScan(basePackages = {"com.mumu.dao"})
public class SpringbootBigEventApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootBigEventApplication.class, args);
    }

}
