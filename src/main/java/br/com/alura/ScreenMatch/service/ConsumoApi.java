package br.com.alura.ScreenMatch.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Classe responsável por fazer requisições HTTP para APIs externas.
 * Utiliza o HttpClient nativo do Java (disponível a partir do Java 11).
 */
public class ConsumoApi {

    /**
     * Faz uma requisição GET para a URL informada e retorna o corpo da resposta como String (JSON).
     *
     * @param endereco URL completa da API (já com os parâmetros de busca e a API key)
     * @return o JSON retornado pela API em formato de String
     */
    public String obterDados(String endereco) {
        // Cria o cliente HTTP
        HttpClient client = HttpClient.newHttpClient();

        // Monta a requisição com a URL fornecida
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();

        HttpResponse<String> response = null;
        try {
            // Envia a requisição e aguarda a resposta (corpo como String)
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            // Erro de I/O (ex: sem conexão com a internet)
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            // Thread foi interrompida durante a espera da resposta
            throw new RuntimeException(e);
        }

        // Extrai o corpo da resposta (o JSON em si)
        String json = response.body();
        return json;
    }
}