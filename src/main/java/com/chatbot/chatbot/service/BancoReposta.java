package com.chatbot.chatbot.service;

import com.chatbot.chatbot.model.Resposta;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class BancoReposta {

    private List<Resposta> respostas = new ArrayList<>();
    private final String ARQUIVO_JSON = "data/respostas.json";

    @PostConstruct
    public void init() {
        File arquivo = new File(ARQUIVO_JSON);
        if(!arquivo.exists()) {
            arquivo.getParentFile().mkdirs();
            respostas = new ArrayList<>();
            return;
        }
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            respostas = objectMapper.readValue(arquivo,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, Resposta.class));
        } catch (Exception e) {
            respostas = new ArrayList<>();
            e.printStackTrace();
        }
    }

    public String buscaPergunta(String perguntaUsuario){

        for(Resposta r : respostas){
            if(perguntaUsuario.toLowerCase().contains(r.getPergunta().toLowerCase()))
                return r.getResposta();
        }
        return "Desculpe! Não entendi.";
    }

    public void adicionarResposta(Resposta novaResposta) {
        try {

            respostas.add(novaResposta);

            ObjectMapper objectMapper = new ObjectMapper();
            File arquivo = new File(ARQUIVO_JSON);
            arquivo.getParentFile().mkdirs(); // garante que a pasta exista
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(arquivo, respostas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
