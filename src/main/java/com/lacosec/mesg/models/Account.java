package com.lacosec.mesg.models;

import java.util.List;

public class Account {

    String publicKey;
    List<String> deviceTokens;

    public Account(String pubKey, List<String> deviceTokens) {
        this.publicKey = pubKey;
        this.deviceTokens = deviceTokens;
    }

    public Account() {}

    public String getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public List<String> getDeviceTokens() {
        return deviceTokens;
    }

    public void setDeviceTokens(List<String> deviceTokens) {
        this.deviceTokens = deviceTokens;
    }
}
