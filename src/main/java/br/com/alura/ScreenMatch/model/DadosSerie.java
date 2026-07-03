package br.com.alura.ScreenMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Record que representa os dados brutos de uma série retornados pela API OMDB.
 *
 * Funciona igual ao DadosEpisodio: é um objeto imutável apenas para transporte
 * dos dados da API até o momento em que vamos criar uma entidade Serie de verdade.
 *
 * Os @JsonAlias mapeiam os nomes dos campos do JSON para os atributos Java:
 * - "Title"        -> titulo
 * - "totalSeasons" -> totalTemporadas
 * - "imdbRating"   -> avaliacao
 * - "Genre"        -> genero
 * - "Actors"       -> atores
 * - "Poster"       -> poster
 * - "Plot"         -> sinopse
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao,
                         @JsonAlias("Genre") String genero,
                         @JsonAlias("Actors") String atores,
                         @JsonAlias("Poster") String poster,
                         @JsonAlias("Plot") String sinopse) {
}
