package com.hoptalk.core.config.db;

import com.hoptalk.setting.AbstractDbSetting;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * @author Saugat Thapaliya
 */
@Slf4j
@EnableTransactionManagement
public abstract class AbstractDbConfig {

    private static final String QUERY = "SELECT 1";

    protected DataSource buildDataSource(AbstractDbSetting dbSetting) {
        log.info("Building datasource for {}", dbSetting.toString());

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(dbSetting.getUrl());
        config.setDriverClassName(dbSetting.getDatabaseDriverName());
        config.setUsername(dbSetting.getUsername());
        config.setPassword(dbSetting.getPassword());

        // Pool size configuration
        config.setMaximumPoolSize(dbSetting.getMaxPool());
        config.setMaxLifetime(dbSetting.getMaxWait());
        config.setConnectionTimeout(dbSetting.getMaxWait());

        // Validation & test
        if (dbSetting.isTestOnBorrow()) {
            config.setConnectionTestQuery(QUERY);
        }
        config.setLeakDetectionThreshold(dbSetting.getLeakDetectionThresholdMs());
        return new HikariDataSource(config);
    }

    protected PlatformTransactionManager buildTransactionManager(EntityManagerFactory factoryBean) {
        return new JpaTransactionManager(factoryBean);
    }

}
