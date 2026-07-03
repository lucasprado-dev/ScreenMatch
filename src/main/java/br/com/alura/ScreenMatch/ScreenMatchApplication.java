package br.com.alura.ScreenMatch;

import br.com.alura.ScreenMatch.principal.Principal;
import br.com.alura.ScreenMatch.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Spring Boot.
 *
 * @SpringBootApplication -> anotação que combina três outras:
 *   - @Configuration: esta classe pode definir beans do Spring
 *   - @EnableAutoConfiguration: o Spring configura tudo automaticamente com base nas dependências
 *   - @ComponentScan: o Spring escaneia o pacote em busca de componentes (@Service, @Repository, etc.)
 *
 * Implementa CommandLineRunner para que o método run() seja executado
 * automaticamente logo após a aplicação subir — ideal para apps de console.
 */
@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	/**
	 * @Autowired -> o Spring injeta automaticamente uma instância de SerieRepository aqui.
	 * Não precisamos dar "new SerieRepository()" — o Spring gerencia isso.
	 */
	@Autowired
	private SerieRepository repositorio;

	// Ponto de entrada da JVM: inicializa o contexto do Spring Boot
	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}

	/**
	 * Executado automaticamente após o Spring Boot subir.
	 * Instancia a classe Principal (passando o repositório) e exibe o menu interativo.
	 */
	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repositorio);
		principal.exibeMenu();
	}
}