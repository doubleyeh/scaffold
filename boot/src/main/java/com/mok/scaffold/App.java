package com.mok.scaffold;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;


@EnableJdbcAuditing
@SpringBootApplication(scanBasePackages = "com.mok.scaffold")
@EnableJdbcRepositories
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
