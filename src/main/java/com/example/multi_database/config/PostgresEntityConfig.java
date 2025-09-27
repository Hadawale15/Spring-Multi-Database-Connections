package com.example.multi_database.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

import javax.sql.DataSource;


@Configuration
public class PostgresEntityConfig extends AbstractJpaConfig {
    @Bean(name = "postgresDataSource")
    @ConfigurationProperties(prefix="spring.datasource.postgres")
    public DataSource postgresDataSource() {
        // Configure and return PostgreSQL DataSource
        return DataSourceBuilder.create().build();
    }



    @Bean(name = "postgresEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean postgresEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("postgresDataSource") DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.example.multi_database.postgres.entity")
                .persistenceUnit("postgres")
                .properties(hibernateProperties("org.hibernate.dialect.PostgreSQLDialect"))
                .build();
    }
}
