package br.com.alura.ScreenMatch.service;

import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;

/**
 * Classe de integração com a API da OpenAI para tradução de textos.
 *
 * Atualmente não está sendo usada (a chamada em Serie.java está comentada),
 * mas a estrutura está pronta para quando quiser ativar.
 */
public class ConsultaChatGPT {

    /**
     * Envia um texto para a API da OpenAI e retorna sua tradução para o português.
     *
     * @param texto o texto em inglês a ser traduzido (normalmente a sinopse da série)
     * @return o texto traduzido para o português
     */
    public static String obterTraducao(String texto) {
        // Inicializa o serviço com a chave de API da OpenAI
        OpenAiService service = new OpenAiService("cole aqui sua chave da OpenAI");

        // Monta a requisição para o modelo gpt-3.5-turbo-instruct
        CompletionRequest requisicao = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")
                .prompt("traduza para o português o texto: " + texto)
                .maxTokens(1000)      // limite de tokens na resposta
                .temperature(0.7)     // criatividade da resposta (0 = conservador, 1 = criativo)
                .build();

        var resposta = service.createCompletion(requisicao);

        // A resposta pode ter múltiplas "escolhas"; pegamos sempre a primeira
        return resposta.getChoices().get(0).getText();
    }
}