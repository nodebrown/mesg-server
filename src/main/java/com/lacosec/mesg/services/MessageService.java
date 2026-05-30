package com.lacosec.mesg.services;

import com.google.cloud.firestore.DocumentSnapshot;
import com.lacosec.mesg.dtos.SendMessageRequest;
import com.lacosec.mesg.models.Message;
import com.lacosec.mesg.utils.IdUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MessageService {

    @Autowired
    DataService dataService;

    @Autowired
    DeviceService deviceService;

    private static final String collectionName = "messages";

    public String postMessage(SendMessageRequest messageRequest, String senderKey) {
        String messageId = UUID.randomUUID().toString();
        Message message = new Message(messageId, messageRequest.recipient(),
                senderKey, messageRequest.content(), messageRequest.signature(),
                messageRequest.encryptedSymmetricKey(),
                messageRequest.iv(),
                messageRequest.timeStamp());

        dataService.set(collectionName, messageId, message);

        String senderKeyHash = IdUtil.keyToId(senderKey);

        deviceService.sendMessage(messageRequest.recipient(), senderKeyHash + "::" + messageId);

        return messageId;
    }

    public List<Message> getMessages(String receiver) {
        if (receiver == null) {
            return null;
        }

        List<DocumentSnapshot> messageDocuments = dataService.search(collectionName, "recieverKey", receiver,
                "read", false);

        List<Message> messages = new ArrayList<>();
        messageDocuments.forEach(document -> messages.add(document.toObject(Message.class)));
        messages.forEach(message -> {
            message.setRead(true);
            dataService.set(collectionName, message.getMessageId(), message);
        });
        return messages;
    }
}
