package com.chatbot.chatbot.service;

import com.chatbot.chatbot.model.Resposta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Service

public class ChatBot {

    private BancoReposta banco;
    public ChatBot() {

    }
    @Autowired
    public ChatBot(BancoReposta bancoReposta) {
        this.banco = bancoReposta;
    }

    public String processar(String pergunta) {
        return banco.buscaPergunta(pergunta);
    }

    @GetMapping
    public String conversar(@RequestParam String pergunta) {
        String resposta = banco.buscaPergunta(pergunta);

        if (resposta.equals("Desculpe! Não entendi.")) {
            return "Desculpe! Não entendi. Quer me ensinar a resposta?";
        }
        return resposta;
    }

    @PostMapping("/ensinar")
    public String ensinar(@RequestParam String pergunta, @RequestParam String resposta) {
        banco.adicionarResposta(new Resposta(pergunta, resposta));
        return "Obrigado! Aprendi uma nova resposta.";
    }
}
