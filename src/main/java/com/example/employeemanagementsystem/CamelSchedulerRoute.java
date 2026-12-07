package com.example.employeemanagementsystem;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class CamelSchedulerRoute extends RouteBuilder {

    @Override
    public void configure() {

        // Har din subah 9 baje aur shaam 6 baje route trigger hoga
        from("quartz://camelScheduler/dailyApiCall?cron=0+0+9,18+*+*+?")
                .routeId("daily-api-scheduler")
                .log("Scheduled API call started")
                .to("direct:fetchExternalApi")
                .log("Scheduled API call completed");
    }
}