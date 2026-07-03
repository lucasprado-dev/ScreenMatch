package br.com.alura.ScreenMatch.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Entidade JPA que representa um episódio no banco de dados.
 *
 * @Entity  -> indica ao JPA/Hibernate que esta classe é uma tabela no banco.
 * @Table   -> define o nome da tabela como "episodios".
 */
@Entity
@Table(name = "episodios")
public class Episodio {

    @Id // -> chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // -> valor gerado automaticamente pelo banco (auto increment)
    private Long id;

    private Integer temporada;        // número da temporada a que pertence
    private String titulo;            // título do episódio
    private Integer numeroEpisodio;   // número do episódio dentro da temporada
    private Double avaliacao;         // nota no IMDB (convertida de String para Double)
    private LocalDate dataLancamento; // data de lançamento (convertida de String para LocalDate)

    /**
     * Relacionamento: muitos episódios pertencem a uma série.
     * @ManyToOne -> N episódios para 1 série.
     * O JPA cria automaticamente uma coluna "serie_id" na tabela de episódios (chave estrangeira).
     */
    @ManyToOne
    private Serie serie;

    // Construtor vazio obrigatório para o JPA conseguir instanciar o objeto ao recuperar do banco
    public Episodio(){}

    /**
     * Construtor principal: recebe o número da temporada e os dados brutos do episódio (vindo da API)
     * e os converte para os tipos corretos do Java.
     *
     * @param numeroTemporada número da temporada (ex: 1, 2, 3...)
     * @param dadosEpisodio   objeto com os dados brutos vindos da API OMDB
     */
    public Episodio(Integer numeroTemporada, DadosEpisodio dadosEpisodio) {
        this.temporada = numeroTemporada;
        this.titulo = dadosEpisodio.titulo();
        this.numeroEpisodio = dadosEpisodio.numero();

        try {
            // A API retorna a avaliação como String (ex: "8.5"), então convertemos para Double
            this.avaliacao = Double.valueOf(dadosEpisodio.avaliacao());
        } catch (NumberFormatException ex) {
            // Se a String não puder ser convertida (ex: "N/A"), usamos 0.0 como padrão
            this.avaliacao = 0.0;
        }

        try {
            // A API retorna a data como String (ex: "2011-04-17"), então convertemos para LocalDate
            this.dataLancamento = LocalDate.parse(dadosEpisodio.dataLancamento());
        } catch (DateTimeParseException ex) {
            // Se a data vier em formato inválido ou vazia, deixamos null
            this.dataLancamento = null;
        }
    }

    // ========================
    // Getters e Setters padrão
    // ========================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Serie getSerie() { return serie; }
    public void setSerie(Serie serie) { this.serie = serie; }

    public Integer getTemporada() { return temporada; }
    public void setTemporada(Integer temporada) { this.temporada = temporada; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getNumeroEpisodio() { return numeroEpisodio; }
    public void setNumeroEpisodio(Integer numeroEpisodio) { this.numeroEpisodio = numeroEpisodio; }

    public Double getAvaliacao() { return avaliacao; }
    public void setAvaliacao(Double avaliacao) { this.avaliacao = avaliacao; }

    public LocalDate getDataLancamento() { return dataLancamento; }
    public void setDataLancamento(LocalDate dataLancamento) { this.dataLancamento = dataLancamento; }

    // Representação textual do episódio (usada nos System.out.println)
    @Override
    public String toString() {
        return "temporada=" + temporada +
                ", titulo='" + titulo + '\'' +
                ", numeroEpisodio=" + numeroEpisodio +
                ", avaliacao=" + avaliacao +
                ", dataLancamento=" + dataLancamento;
    }
}