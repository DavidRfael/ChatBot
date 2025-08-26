package com.chatbot.chatbot.model;

import lombok.Data;

@Data
public class Resposta {
    private String resposta;
    private String pergunta;


    public Resposta() {}

    public Resposta(String pergunta, String resposta) {
        this.pergunta = pergunta;
        this.resposta = resposta;
    }
    public String getResposta() {
        return resposta;
    }

    public void setResposta(String resposta) {
        this.resposta = resposta;
    }

    public String getPergunta() {
        return pergunta;
    }

    public void setPergunta(String pergunta) {
        this.pergunta = pergunta;
    }
}
