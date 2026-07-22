package com.example.crud.configuration;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.example.tiny.repository",
        entityManagerFactoryRef = "tinyEntityManager",
        transactionManagerRef = "tinyTransactionManager"
)
public class TinyDbConfig {

	@Bean
	@ConfigurationProperties("tiny.datasource")
	public DataSourceProperties tinyDataSourceProperties() {
	    return new DataSourceProperties();
	}

	@Bean
	public DataSource tinyDataSource() {
	    return tinyDataSourceProperties()
	            .initializeDataSourceBuilder()
	            .build();
	}

    @Bean(name = "tinyEntityManager")
    public LocalContainerEntityManagerFactoryBean tinyEntityManager(
            EntityManagerFactoryBuilder builder) {

        return builder
                .dataSource(tinyDataSource())
                .packages("com.example.tiny.entity")
                .persistenceUnit("tiny")
                .build();
    }

    @Bean(name = "tinyTransactionManager")
    public PlatformTransactionManager tinyTransactionManager(
            @Qualifier("tinyEntityManager")
            EntityManagerFactory emf) {

        return new JpaTransactionManager(emf);
    }
}
