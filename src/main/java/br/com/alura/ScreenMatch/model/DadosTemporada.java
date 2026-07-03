package br.com.alura.ScreenMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Record que representa os dados brutos de uma temporada retornados pela API OMDB.
 *
 * Cada temporada tem um número e uma lista de episódios.
 * O campo "Episodes" no JSON é uma lista, então mapeamos para List<DadosEpisodio>.
 *
 * - "Season"   -> numero (ex: 1, 2, 3...)
 * - "Episodes" -> lista de DadosEpisodio (cada item da lista é desserializado
 *                 automaticamente pelo Jackson usando o record DadosEpisodio)
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosTemporada(@JsonAlias("Season") Integer numero,
                             @JsonAlias("Episodes") List<DadosEpisodio> episodios) {
}