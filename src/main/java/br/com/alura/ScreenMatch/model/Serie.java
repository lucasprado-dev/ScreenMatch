package br.com.alura.ScreenMatch.model;

import br.com.alura.ScreenMatch.service.ConsultaChatGPT;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/**
 * Entidade JPA que representa uma série no banco de dados.
 *
 * @Entity -> indica ao JPA que esta classe é mapeada para uma tabela no banco.
 * @Table  -> define o nome da tabela como "series".
 */
@Entity
@Table(name = "series")
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // -> id gerado automaticamente pelo banco
    private Long id;

    // @Column(name = "nomeDaSerie") -> descomentado, renomearia a coluna no banco
    @Column(unique = true) // -> garante que não existam duas séries com o mesmo título
    private String titulo;

    private Integer totalTemporadas;
    private Double avaliacao;

    /**
     * @Enumerated(EnumType.STRING) -> salva o enum como texto no banco (ex: "DRAMA")
     * em vez de salvar o índice numérico (0, 1, 2...), o que seria mais frágil.
     */
    @Enumerated(EnumType.STRING)
    private Categoria genero;

    private String atores;
    private String poster;
    private String sinopse;

    /**
     * Relacionamento: uma série tem muitos episódios.
     * @OneToMany -> 1 série para N episódios.
     * mappedBy = "serie" -> diz ao JPA que o lado "dono" do relacionamento
     * é o atributo "serie" dentro da classe Episodio (lá está a chave estrangeira).
     */
    @OneToMany(mappedBy = "serie")
    private List<Episodio> episodios = new ArrayList<>();

    // Construtor vazio obrigatório para o JPA recuperar objetos do banco
    public Serie(){}

    /**
     * Construtor que recebe os dados brutos da API (DadosSerie) e os converte
     * para os tipos e formatos que a entidade precisa.
     *
     * @param dadosSerie objeto com os dados vindos da API OMDB
     */
    public Serie(DadosSerie dadosSerie){
        this.titulo = dadosSerie.titulo();
        this.totalTemporadas = dadosSerie.totalTemporadas();

        // OptionalDouble.of(...).orElse(0.0) -> converte a avaliação para Double;
        // se falhar, usa 0.0. (Aqui o orElse não chega a ser necessário pois Double.valueOf
        // já lançaria exceção antes, mas é uma camada extra de segurança.)
        this.avaliacao = OptionalDouble.of(Double.valueOf(dadosSerie.avaliacao())).orElse(0.0);

        // O gênero vem como "Action, Drama, Crime" -> pegamos apenas o primeiro valor antes da vírgula
        // e convertemos para o enum Categoria usando o método fromString
        this.genero = Categoria.fromString(dadosSerie.genero().split(",")[0].trim());

        this.atores = dadosSerie.atores();
        this.poster = dadosSerie.poster();

        // Linha abaixo usaria a API do ChatGPT para traduzir a sinopse automaticamente.
        // Está comentada provavelmente para não consumir créditos da OpenAI durante os estudos.
        // this.sinopse = ConsultaChatGPT.obterTraducao(dadosSerie.sinopse()).trim();
        this.sinopse = dadosSerie.sinopse();
    }

    // Representação textual da série (usada nos System.out.println)
    @Override
    public String toString() {
        return "Genero: " + genero +
                ", titulo: '" + titulo + '\'' +
                ", total de temporadas: " + totalTemporadas +
                ", avaliação: " + avaliacao +
                ", atores: '" + atores + '\'' +
                ", poster: '" + poster + '\'' +
                ", sinopse: '" + sinopse + '\'' +
                '}';
    }

    // ========================
    // Getters e Setters padrão
    // ========================

    public List<Episodio> getEpisodios() { return episodios; }
    public void setEpisodios(List<Episodio> episodios) { this.episodios = episodios; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getTotalTemporadas() { return totalTemporadas; }
    public void setTotalTemporadas(Integer totalTemporadas) { this.totalTemporadas = totalTemporadas; }

    public Double getAvaliacao() { return avaliacao; }
    public void setAvaliacao(Double avaliacao) { this.avaliacao = avaliacao; }

    public Categoria getGenero() { return genero; }
    public void setGenero(Categoria genero) { this.genero = genero; }

    public String getAtores() { return atores; }
    public void setAtores(String atores) { this.atores = atores; }

    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }
}