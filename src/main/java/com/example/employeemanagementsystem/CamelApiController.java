package com.example.employeemanagementsystem;

import org.apache.camel.ProducerTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CamelApiController {

    private final ProducerTemplate producerTemplate;

    public CamelApiController(ProducerTemplate producerTemplate) {
        this.producerTemplate = producerTemplate;
    }

    @GetMapping("/api/camel/external")
    public String callExternalApi() {
        return producerTemplate.requestBody(
                "direct:fetchExternalApi",
                null,
                String.class
        );
    }
}