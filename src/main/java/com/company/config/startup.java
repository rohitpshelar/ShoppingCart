package com.company.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;

import java.awt.*;
import java.net.URI;

@Configuration
@Profile("dev")
public class startup {

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser() {
        try {
            String url = "http://localhost:8080/swagger-ui/index.html";
            System.out.println("Opening browser: " + url);

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                System.out.println("Desktop not supported, cannot open browser automatically. Please click above link");
            }
            System.out.println("NOTE : Client data in InMemoryClientRepository - IND001, PRO001, PRO002");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
