package com.satya.emailsending.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
 
    public static final String QUEUE = "conversion-queue";
    public static final String EXCHANGE = "conversion-exchange";
    public static final String ROUTING_KEY = "conversion-routing";


    @Bean
    public Queue queue() {
        return new Queue(QUEUE, true);
    }
    
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.setTrustedPackages("*"); // Allow messages from any package
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }
    
}
