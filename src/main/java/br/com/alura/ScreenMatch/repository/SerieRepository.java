package br.com.alura.ScreenMatch.repository;

import br.com.alura.ScreenMatch.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de acesso ao banco de dados para a entidade Serie.
 *
 * Ao estender JpaRepository<Serie, Long>, o Spring Data JPA já nos fornece
 * automaticamente os principais métodos de CRUD sem precisar escrever nada:
 *
 * - repositorio.save(serie)      -> insere ou atualiza uma série
 * - repositorio.findAll()        -> retorna todas as séries
 * - repositorio.findById(id)     -> busca por ID
 * - repositorio.delete(serie)    -> remove uma série
 * ... entre outros.
 *
 * O segundo parâmetro (Long) é o tipo da chave primária da entidade.
 */
public interface SerieRepository extends JpaRepository<Serie, Long>{
}