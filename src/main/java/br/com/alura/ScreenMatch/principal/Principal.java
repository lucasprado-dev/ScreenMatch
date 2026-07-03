package br.com.alura.ScreenMatch.principal;

import br.com.alura.ScreenMatch.model.DadosSerie;
import br.com.alura.ScreenMatch.model.DadosTemporada;
import br.com.alura.ScreenMatch.model.Episodio;
import br.com.alura.ScreenMatch.model.Serie;
import br.com.alura.ScreenMatch.repository.SerieRepository;
import br.com.alura.ScreenMatch.service.ConsumoApi;
import br.com.alura.ScreenMatch.service.ConverteDados;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe responsável pelo menu interativo da aplicação no console.
 * É aqui que o usuário interage com o sistema — escolhendo buscar séries,
 * buscar episódios ou listar o que já foi salvo.
 */
public class Principal {

    private Scanner leitura = new Scanner(System.in); // lê a entrada do usuário no console
    private ConsumoApi consumo = new ConsumoApi();     // faz as requisições HTTP para a API OMDB
    private ConverteDados conversor = new ConverteDados(); // converte JSON para objetos Java
    private List<DadosSerie> dadosSerie = new ArrayList<>(); // lista auxiliar (não está sendo usada ativamente)
    private SerieRepository repositorio; // interface de acesso ao banco de dados
    private final String ENDERECO = "https://www.omdbapi.com/?t="; // base da URL da API OMDB
    private final String API_KEY = "&apikey=6585022c";             // chave de autenticação da API

    // Construtor: recebe o repositório injetado pelo Spring (via ScreenmatchApplication)
    public Principal(SerieRepository repositorio) {
        this.repositorio = repositorio;
    }

    // Lista de séries carregadas do banco, usada em buscas locais
    private List<Serie> series = new ArrayList<>();

    /**
     * Exibe o menu no console e aguarda a escolha do usuário em loop
     * até que a opção 0 (Sair) seja selecionada.
     */
    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Buscar séries
                    2 - Buscar episódios
                    3 - Listar series buscadas
                    
                    0 - Sair                                 
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine(); // limpa o buffer após ler o número (evita bug de linha em branco)

            switch (opcao) {
                case 1:
                    buscarSerieWeb();
                    break;
                case 2:
                    buscarEpisodioPorSerie();
                    break;
                case 3:
                    listarSeriesBuscadas();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    /**
     * Busca os dados de uma série na API OMDB e salva no banco de dados.
     * A linha dadosSerie.add(dados) está comentada pois não usamos mais a lista em memória —
     * agora persistimos direto no banco via repositório.
     */
    private void buscarSerieWeb() {
        DadosSerie dados = getDadosSerie();
//        dadosSerie.add(dados);
        Serie serie = new Serie(dados); // converte o DTO (DadosSerie) para a entidade (Serie)
        repositorio.save(serie);        // persiste no banco de dados
        System.out.println(dados);
    }

    /**
     * Solicita o nome da série ao usuário, monta a URL com os parâmetros e
     * retorna os dados brutos da API já convertidos para DadosSerie.
     */
    private DadosSerie getDadosSerie() {
        System.out.println("Digite o nome da série para busca");
        var nomeSerie = leitura.nextLine();
        // Substitui espaços por "+" para montar corretamente a URL (padrão de query string)
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        return dados;
    }

    /**
     * Busca todos os episódios de uma série já salva no banco.
     *
     * Fluxo:
     * 1. Lista as séries existentes no banco
     * 2. Usuário digita o nome da série desejada
     * 3. Busca a série na lista local (por correspondência parcial no título)
     * 4. Para cada temporada, faz uma requisição à API e coleta os episódios
     * 5. Converte os DadosEpisodio em Episodio (entidade) e salva no banco
     */
    private void buscarEpisodioPorSerie() {
        System.out.println("Serie existente: ");
        listarSeriesBuscadas();
        System.out.printf("Escolha uma serie pelo nome: ");
        var nomeSerie = leitura.nextLine();

        // Busca na lista local (carregada do banco) ignorando maiúsculas/minúsculas
        Optional<Serie> serie = series.stream()
                .filter(s -> s.getTitulo().toLowerCase().contains(nomeSerie.toLowerCase()))
                .findFirst();

        if (serie.isPresent()) {
            var serieEncontrada = serie.get();
            List<DadosTemporada> temporadas = new ArrayList<>();

            // Itera por cada temporada e faz uma requisição separada para a API
            for (int i = 1; i <= serieEncontrada.getTotalTemporadas(); i++) {
                var json = consumo.obterDados(ENDERECO + serieEncontrada.getTitulo().replace(" ", "+") + "&season=" + i + API_KEY);
                DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
                temporadas.add(dadosTemporada);
            }
            temporadas.forEach(System.out::println);

            // Transforma a lista de temporadas (cada uma com seus episódios) em uma lista plana de Episodio
            // flatMap "achata" a estrutura: [[ep1, ep2], [ep3, ep4]] -> [ep1, ep2, ep3, ep4]
            List<Episodio> episodios = temporadas.stream()
                    .flatMap(d -> d.episodios().stream()
                            .map(e -> new Episodio(d.numero(), e))) // passa o número da temporada para cada episódio
                    .collect(Collectors.toList());

            serieEncontrada.setEpisodios(episodios); // associa os episódios à série
            repositorio.save(serieEncontrada);        // salva a série (com os episódios) no banco
        } else {
            System.out.println("Serie não encontrada.");
        }
    }

    /**
     * Lista todas as séries salvas no banco, ordenadas por gênero.
     * Também atualiza a lista local "series" que é usada na busca de episódios.
     */
    private void listarSeriesBuscadas(){
        series = repositorio.findAll(); // busca todas as séries do banco
        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero)) // ordena pelo gênero (enum como String)
                .forEach(System.out::println); // imprime cada série usando o toString()
    }
}