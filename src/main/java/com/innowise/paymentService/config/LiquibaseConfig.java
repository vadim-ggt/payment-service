package com.innowise.paymentService.config;

import jakarta.annotation.PostConstruct;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.resource.ClassLoaderResourceAccessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LiquibaseConfig {

    @Value("${spring.mongodb.uri}")
    private String uri;

    @Value("${spring.liquibase.change-log}")
    private String changeLog;

    @PostConstruct
    public void runLiquibase() {
        try {
            System.out.println("starting Liquibase");

            Database database = DatabaseFactory.getInstance()
                    .openDatabase(uri, null, null, null, new ClassLoaderResourceAccessor());

            try (Liquibase liquibase = new Liquibase(changeLog, new ClassLoaderResourceAccessor(), database)) {
                liquibase.update("");
            }
        } catch (Exception e) {
            throw new RuntimeException("Liquibase update failed", e);
        }
    }
}
