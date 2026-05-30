package com.lacosec.mesg.dtos;

import java.time.Instant;

public record TokenPack(String publicKey, Instant createdTime) {
}
