package br.com.devstore.model;

import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.interfaces.Vendavel;

import java.util.Objects;

public abstract class Produto implements Vendavel {

    private int codigo;
    private String nome;
    private double precoBase;
    private int quantidadeEstoque;

    public Produto(int codigo, String nome, double precoBase, int quantidadeEstoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.precoBase = Math.max(0, precoBase);
        this.quantidadeEstoque = Math.max(0, quantidadeEstoque);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo > 0) {
            this.codigo = codigo;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        }
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (precoBase >= 0) {
            this.precoBase = precoBase;
        }
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque >= 0) {
            this.quantidadeEstoque = quantidadeEstoque;
        }
    }

    public void debitarEstoque(int quantidade) throws EstoqueEsgotadoException {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade para debito deve ser maior que zero.");
        }
        if (quantidade > quantidadeEstoque) {
            throw new EstoqueEsgotadoException("Estoque insuficiente de " + nome
                    + ". Solicitado: " + quantidade + " | Disponivel: " + quantidadeEstoque);
        }
        quantidadeEstoque -= quantidade;
    }

    public void creditarEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEstoque += quantidade;
        }
    }

    public abstract String formatarParaArquivo();

    @Override
    public String obterFicha() {
        return String.format("[%03d] %-22s | R$ %8.2f | Qtd: %3d",
                codigo, nome, calcularPrecoFinal(), quantidadeEstoque);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Produto)) {
            return false;
        }
        return codigo == ((Produto) o).codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return obterFicha();
    }
}
