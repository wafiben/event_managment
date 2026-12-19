package org.project.event_managment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableJpaRepositories(
        basePackages = "org.project.event_managment.infrastructure"
)
@EntityScan(
        basePackages = "org.project.event_managment.infrastructure"
)
public class DemoEventManagmentApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoEventManagmentApplication.class, args);
    }
}