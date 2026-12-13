package org.example.contesthub;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.contesthub.mapper")
public class ContestHubApplication
{

    public static void main(String[] args)
    {
        SpringApplication.run(ContestHubApplication.class, args);
    }

}
