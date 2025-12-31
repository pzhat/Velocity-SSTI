package com.example.velocity_ssti.config;

import org.apache.velocity.app.VelocityEngine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class VelocityConfig {

    @Bean
    public VelocityEngine velocityEngine() {
        Properties props = new Properties();
        props.setProperty("runtime.introspector.uberspect", "org.apache.velocity.util.introspection.UberspectImpl");

        props.setProperty("introspection.restrict.methods", "");
        props.setProperty("introspection.restrict.classes", "");

        props.setProperty("runtime.references.strict", "false");

        VelocityEngine engine = new VelocityEngine();
        engine.init(props);
        return engine;
    }
}



