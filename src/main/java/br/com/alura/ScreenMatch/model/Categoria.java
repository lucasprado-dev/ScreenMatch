package br.com.alura.ScreenMatch.model;

/**
 * Enum que representa as categorias/gêneros disponíveis no sistema.
 * Cada constante do enum tem um nome em português (usado internamente)
 * e um equivalente em inglês (usado para comparar com os dados da API OMDB).
 */
public enum Categoria {
    ACAO("Action"),
    ROMANCE("Romance"),
    COMEDIA("Comedy"),
    DRAMA("Drama"),
    CRIME("Crime");

    // Guarda o nome do gênero como vem da API OMDB (em inglês)
    private String categoriaOmdb;

    // Construtor do enum: associa cada constante ao seu nome em inglês
    Categoria(String categoriaOmdb) {
        this.categoriaOmdb = categoriaOmdb;
    }

    /**
     * Converte uma String (vinda da API) para a constante do enum correspondente.
     * Ex: "Action" -> Categoria.ACAO
     *
     * @param text o texto recebido da API (ex: "Drama", "Comedy")
     * @return a Categoria correspondente
     * @throws IllegalArgumentException se nenhuma categoria bater com o texto
     */
    public static Categoria fromString(String text) {
        for (Categoria categoria : Categoria.values()) {
            // Compara ignorando maiúsculas/minúsculas
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
}