package com.lacosec.mesg.services;

import com.google.cloud.firestore.DocumentSnapshot;
import com.lacosec.mesg.dtos.TokenPack;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    DataService dataService;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final String collectionName = "tokenpacks";

    public String getPublicKeyFromToken(String token) {
        if(token == null) {
            return null;
        }

        DocumentSnapshot tokenPathDoc = dataService.get(collectionName, token);
        if(tokenPathDoc == null) {
            return null;
        }
        TokenPack tokenPack = tokenPathDoc.toObject(TokenPack.class);

        if(tokenPack == null) {
            return null;
        }

        if(isValid(tokenPack)) {
            return tokenPack.publicKey();
        } else {
            dataService.delete(collectionName, token);
        }

        return null;
    }

    private boolean isValid(TokenPack tokenPack) {
        return tokenPack.createdTime().plus(30, ChronoUnit.MINUTES)
                .isAfter(Instant.now());
    }

    public String createToken(String publicKey) {
        String token = UUID.randomUUID().toString().replaceAll("-", "");
        TokenPack tokenPack = new TokenPack(publicKey, Instant.now());
        dataService.set(collectionName, token, tokenPack);
        return token;
    }
}
