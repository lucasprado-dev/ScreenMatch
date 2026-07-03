package br.com.alura.ScreenMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Record que representa os dados brutos de um episódio retornados pela API OMDB.
 *
 * @JsonIgnoreProperties(ignoreUnknown = true) -> ignora campos do JSON que não estão mapeados aqui,
 * evitando erros de desserialização.
 *
 * @JsonAlias -> mapeia o nome do campo no JSON para o nome do atributo no Java.
 * Ex: o campo "Title" no JSON vira "titulo" aqui.
 *
 * Record é uma classe imutável: os atributos são definidos no construtor e
 * não possuem setters — ideal para carregar dados que não serão alterados.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEpisodio(@JsonAlias("Title") String titulo,
                            @JsonAlias("Episode") Integer numero,
                            @JsonAlias("imdbRating") String avaliacao,
                            @JsonAlias("Released") String dataLancamento) {
}