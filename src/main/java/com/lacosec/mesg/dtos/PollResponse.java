package com.lacosec.mesg.dtos;

import com.lacosec.mesg.models.Message;

import java.util.List;

public record PollResponse(boolean available, List<Message> messages, long count) {
}
