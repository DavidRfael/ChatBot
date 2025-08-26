package com.chatbot.chatbot.controller;

import com.chatbot.chatbot.model.Resposta;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private List<Resposta> respostas = new ArrayList<>();
    private String ultimaPerguntaPendente = null;
    private final String ARQUIVO_JSON = "data/respostas.json";

    // Carregar respostas do JSON ao iniciar
    @PostConstruct
    public void init() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            File file = new File(ARQUIVO_JSON);
            if(file.exists()) {
                respostas = mapper.readValue(file, new TypeReference<List<Resposta>>() {});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Salvar respostas no JSON
    private void salvarRespostas() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(ARQUIVO_JSON), respostas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Endpoint único para interação
    @PostMapping("/interagir")
    public ResponseEntity<String> interagir(@RequestBody Map<String, String> map) {
        String mensagem = map.get("mensagem");

        // Se há pergunta pendente, mensagem é a resposta
        if (ultimaPerguntaPendente != null) {
            respostas.add(new Resposta(ultimaPerguntaPendente, mensagem));
            salvarRespostas(); // persiste no JSON
            ultimaPerguntaPendente = null;
            return ResponseEntity.ok("Obrigado! Agora aprendi a resposta.");
        }

        // Verifica se pergunta já existe
        for (Resposta r : respostas) {
            if (r.getPergunta() != null && r.getPergunta().equalsIgnoreCase(mensagem)) {
                return ResponseEntity.ok(r.getResposta());
            }
        }

        // Pergunta nova
        ultimaPerguntaPendente = mensagem;
        return ResponseEntity.ok("Não sei a resposta. Pode me ensinar?");
    }



}
