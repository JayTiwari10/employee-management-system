package com.example.employeemanagementsystem;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

import static org.apache.camel.builder.Builder.simple;

@Component
public class CamelApiRoute extends RouteBuilder {

    @Override
    public void configure() {

        onException(Exception.class)
                .handled(true)
                .log("External API call failed: ${exception.message}");

        // Route 1: External API call
        from("direct:fetchExternalApi")
                .routeId("fetch-external-api")
                .to("https://jsonplaceholder.typicode.com/posts/1")
                .to("direct:processResponse");

        // Route 2: Modify the API response
        from("direct:processResponse")
                .routeId("process-api-response")
                .setBody(simple(
                        "{\"message\":\"Fetched using Apache Camel\",\"data\":${body}}"
                ))
                .log("Modified response: ${body}");
    }
}