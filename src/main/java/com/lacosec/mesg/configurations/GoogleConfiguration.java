package com.lacosec.mesg.configurations;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.FirestoreOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GoogleConfiguration {
    @Bean
    public Firestore firestore() {
        FirestoreOptions options = FirestoreOptions
                .newBuilder()
                .setProjectId("mesgappfirebase")
                .build();

        return options.getService();
    }
}
