package com.example.crud.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import com.example.crud.dto.ChatMessage;

@Controller
public class ChatController {

	@MessageMapping("/send")
	@SendTo("/topic/messages")
	public ChatMessage send(ChatMessage chatMessage) {
        System.out.println("Received : " + chatMessage.getMessage());

		return chatMessage;
	}
}
