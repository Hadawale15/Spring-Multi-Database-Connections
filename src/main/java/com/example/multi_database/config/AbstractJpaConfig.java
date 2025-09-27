package com.example.multi_database.config;

import java.util.HashMap;
import java.util.Map;

public class AbstractJpaConfig {
    protected Map<String, Object> hibernateProperties(String dialect) {
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.dialect", dialect);
        return properties;
    }
}
