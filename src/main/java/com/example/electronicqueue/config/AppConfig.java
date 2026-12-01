
package com.example.electronicqueue.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    // Singleton bean
    @Bean
    @Scope("singleton")
    public QueueSettings queueSettings() {
        return new QueueSettings(20);
    }

    // Prototype bean
    @Bean
    @Scope("prototype")
    public QueueToken queueToken() {
        return new QueueToken();
    }
}
