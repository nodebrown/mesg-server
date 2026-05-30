package com.lacosec.mesg.services;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;

@Service
public class FCMService {

    private static FirebaseMessaging firebaseMessaging;

    static {
        try {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.getApplicationDefault())
                    .setProjectId("mesgappfirebase")
                    .build();
            if(FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                firebaseMessaging = FirebaseMessaging.getInstance();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public String sendMessage(Map<String, String> messageData, String token) {
        Message message = Message.builder()
                .putAllData(messageData)
                .setToken(token)
                .build();

        try {
            return firebaseMessaging.send(message);
        } catch (FirebaseMessagingException e) {
            throw new RuntimeException(e);
        }
    }
}
