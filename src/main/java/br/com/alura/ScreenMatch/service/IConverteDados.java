package br.com.alura.ScreenMatch.service;

/**
 * Interface que define o contrato para conversão de dados JSON.
 *
 * Usar uma interface aqui segue o princípio de inversão de dependência (SOLID):
 * o código que usa a conversão depende da interface, não da implementação concreta.
 * Isso facilita trocar a biblioteca de JSON no futuro sem mexer em quem usa.
 *
 * O metodo usa generics (<T>) para ser flexível e aceitar qualquer tipo de classe.
 */
public interface IConverteDados {
    /**
     * @param json   JSON em formato de String
     * @param classe a classe alvo da desserialização
     * @return objeto do tipo T preenchido com os dados do JSON
     */
    <T> T obterDados(String json, Class<T> classe);
}