package com.lacosec.mesg.controllers;


import com.lacosec.mesg.dtos.AuthRequest;
import com.lacosec.mesg.dtos.AuthResponse;
import com.lacosec.mesg.services.AuthService;
import com.lacosec.mesg.services.SignatureVerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@RestController
@RequestMapping(path = "/auth")
public class AuthController {

    @Autowired
    private SignatureVerificationService signatureVerificationService;

    @Autowired
    AuthService authService;

    @PostMapping
    public AuthResponse authenticate(@RequestBody AuthRequest authRequest) {
        Instant now = Instant.now();

        Instant signedTime =
                Instant.parse(authRequest.timeStamp());

        if(
                signedTime.isBefore(
                        now.minus(15, ChronoUnit.SECONDS))
                        ||
                        signedTime.isAfter(now)
        ) {
            return new AuthResponse(false, null);
        }
        boolean success = signatureVerificationService
                .verifySignature(authRequest.message() + "::::" + authRequest.timeStamp(),
                authRequest.signature(), authRequest.publicKey());
        String token = null;
        if (success) {
            token = authService.createToken(authRequest.publicKey());
        }
        return new AuthResponse(success, token);
    }

}
