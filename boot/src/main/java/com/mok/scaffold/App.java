package com.mok.scaffold;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.mok.scaffold.common.repository.BaseRepositoryFactoryBean;

@EnableJpaAuditing
@SpringBootApplication(scanBasePackages = "com.mok.scaffold")
@EnableJpaRepositories(repositoryFactoryBeanClass = BaseRepositoryFactoryBean.class)
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
