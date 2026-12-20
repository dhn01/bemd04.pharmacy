package com.example.pharmacyservice.utils.info;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BranchInfoPrinter implements ApplicationRunner {

    @Value("${app.branch-name}")
    private String branchName;

    @Value("${app.hotline}")
    private String hotline;

    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    @Override
    public void run(ApplicationArguments args) {
        log.info("=== PHARMACY SERVICE STARTED ===");
        log.info("Branch   : {}", branchName);
        log.info("Hotline  : {}", hotline);
        log.info("Database : {}", datasourceUrl);
    }
}
