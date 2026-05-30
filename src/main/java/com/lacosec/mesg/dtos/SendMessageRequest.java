package com.lacosec.mesg.dtos;

public record SendMessageRequest(String content, String signature, String recipient, String encryptedSymmetricKey,
                                 long timeStamp, String iv) {
}
