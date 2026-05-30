package com.lacosec.mesg.controllers;

import com.lacosec.mesg.dtos.PollResponse;
import com.lacosec.mesg.dtos.SendMessageRequest;
import com.lacosec.mesg.dtos.SendMessageResponse;
import com.lacosec.mesg.models.AuthHolder;
import com.lacosec.mesg.models.Message;
import com.lacosec.mesg.services.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    @Autowired
    MessageService messageService;

    @PostMapping(path = "/send")
    public SendMessageResponse send(@RequestBody SendMessageRequest messageRequest,
                                    @RequestAttribute("authHolder") AuthHolder authHolder) {
        String messageId = messageService.postMessage(messageRequest, authHolder.publicKey());
        return new SendMessageResponse(messageId != null, messageId);
    }

    @GetMapping(path = "/poll")
    public PollResponse pollMessages(@RequestAttribute("authHolder") AuthHolder authHolder) {
        List<Message> messages =  messageService.getMessages(authHolder.publicKey());

        boolean available = false;
        int count = 0;

        if(!ObjectUtils.isEmpty(messages)) {
            available = true;
            count = messages.size();
        }

        return new PollResponse(available, messages, count);
    }
}
