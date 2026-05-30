package com.lacosec.mesg.models;





public class Message {
    private String messageId;
    private String recieverKey;
    private String senderKey;
    private String content;
    private String signature;
    private long timestamp;
    private boolean read;
    private String encryptedSymmetricKey;
    private String iv;

    public Message(String messageId, String recieverKey, String senderKey, String content,
                   String signature, String encryptedSymmetricKey, String iv, long timestamp) {
        this.messageId = messageId;
        this.recieverKey = recieverKey;
        this.senderKey = senderKey;
        this.content = content;
        this.signature = signature;
        this.timestamp = timestamp;
        this.encryptedSymmetricKey = encryptedSymmetricKey;
        this.iv = iv;
        this.read = false;
    }


    public Message() {}


    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getRecieverKey() {
        return recieverKey;
    }

    public void setRecieverKey(String recieverKey) {
        this.recieverKey = recieverKey;
    }

    public String getSenderKey() {
        return senderKey;
    }

    public void setSenderKey(String senderKey) {
        this.senderKey = senderKey;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getEncryptedSymmetricKey() {
        return encryptedSymmetricKey;
    }

    public void setEncryptedSymmetricKey(String encryptedSymmetricKey) {
        this.encryptedSymmetricKey = encryptedSymmetricKey;
    }

    public String getIv() {
        return iv;
    }

    public void setIv(String iv) {
        this.iv = iv;
    }
}
