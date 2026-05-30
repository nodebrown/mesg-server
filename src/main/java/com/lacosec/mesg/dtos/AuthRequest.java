package com.lacosec.mesg.dtos;

public record AuthRequest(String signature, String message, String publicKey, String timeStamp) {
}
