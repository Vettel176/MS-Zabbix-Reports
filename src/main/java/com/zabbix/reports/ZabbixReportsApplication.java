package com.zabbix.reports;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
//import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@ComponentScan(basePackages = {"com.zabbix.reports.*"})
@EntityScan(basePackages ={"com.zabbix.reports.*"})
@EnableJpaRepositories(basePackages ={ "com.zabbix.reports.*"})
@SpringBootApplication
@EnableDiscoveryClient
public class ZabbixReportsApplication{

    public static void main(String[] args) {
        SpringApplication.run(ZabbixReportsApplication.class, args);
        final int a = 010;
        System.out.println(a);
    }
 
}
