package com.roomai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration // <--- הסבר 1
public class ClientConfig {

    @Bean // <--- הסבר 2
    public RestClient pythonClient() {
        // שינוי: במקום לקבל builder כארגומנט, אנחנו יוצרים אותו פה
        return RestClient.builder()
                .baseUrl("http://localhost:5000")
                .build();
    }
}