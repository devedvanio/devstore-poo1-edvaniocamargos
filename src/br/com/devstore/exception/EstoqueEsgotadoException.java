package br.com.devstore.exception;

public class EstoqueEsgotadoException extends Exception {

    public EstoqueEsgotadoException(String mensagem) {
        super(mensagem);
    }

    public EstoqueEsgotadoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
