package com.example.velocity_ssti.service;

import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.stereotype.Service;

import java.io.StringWriter;

@Service
public class SSTIService {

    private final VelocityEngine velocityEngine;

    public SSTIService(VelocityEngine velocityEngine) {
        this.velocityEngine = velocityEngine;
    }

    public String render(String template, VelocityContext context) {
        StringWriter writer = new StringWriter();
        velocityEngine.evaluate(context, writer, "ssti", template);
        return writer.toString();
    }
}
