package br.com.alura.ScreenMatch.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Implementação da interface IConverteDados.
 * Responsável por desserializar um JSON (String) para um objeto Java do tipo desejado.
 *
 * Usa o ObjectMapper do Jackson para fazer essa conversão.
 */
public class ConverteDados implements IConverteDados {

    // ObjectMapper é a classe central do Jackson para ler e escrever JSON
    private ObjectMapper mapper = new ObjectMapper();

    /**
     * Converte uma String JSON para um objeto do tipo T.
     *
     * O uso de generics (<T>) permite que esse método funcione para qualquer classe:
     * DadosSerie, DadosTemporada, DadosEpisodio, etc.
     *
     * @param json   o JSON em formato de String
     * @param classe a classe para a qual o JSON será convertido (ex: DadosSerie.class)
     * @return uma instância de T preenchida com os dados do JSON
     */
    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e) {
            // Lança RuntimeException se o JSON estiver malformado ou incompatível com a classe
            throw new RuntimeException(e);
        }
    }
}