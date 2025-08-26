package com.chatbot.chatbot;

import com.chatbot.chatbot.service.ChatBot;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ChatbotApplicationTests {

	@Test
	public void testeRespostaOla() {
		ChatBot bot = new ChatBot();
		String resposta = bot.processar("olá");
		assertEquals("Olá! Como posso te ajudar hoje?", resposta);
	}
}
