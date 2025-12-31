package com.example.velocity_ssti.controller;

import com.example.velocity_ssti.filter.SSTIFilter;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.StringWriter;

@RestController
public class SSTIController {

    @Autowired
    private VelocityEngine velocityEngine;

    @GetMapping("/ssti")
    public String render(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int level
    ) {
        String filteredName = SSTIFilter.apply(name, level);
        String template = "Hello " + filteredName;

        VelocityContext context = new VelocityContext();
        context.put("obj", new Object());

        context.put("appName", "Velocity SSTI Lab");
        context.put("dbUser", "admin");
        context.put("dbPassword", "super_secret_password");
        context.put("flag", "FLAG{velocity_ssti_data_leak}");


        StringWriter writer = new StringWriter();

        velocityEngine.evaluate(
                context,
                writer,
                "ssti",
                template
        );

        return writer.toString();
    }

}