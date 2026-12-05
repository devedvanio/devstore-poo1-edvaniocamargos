package br.com.devstore.service;

import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.interfaces.Vendavel;
import br.com.devstore.model.Produto;

import java.util.ArrayList;
import java.util.List;

public class CaixaDevStore {

    private final List<Vendavel> carrinho;

    public CaixaDevStore() {
        carrinho = new ArrayList<>();
    }

    public boolean adicionarAoCarrinho(Vendavel item) throws EstoqueEsgotadoException {
        if (item == null) {
            return false;
        }
        if (item instanceof Produto) {
            ((Produto) item).debitarEstoque(1);
        }
        return carrinho.add(item);
    }

    public boolean removerDoCarrinho(int indice) {
        if (indice < 0 || indice >= carrinho.size()) {
            return false;
        }
        Vendavel removido = carrinho.remove(indice);
        if (removido instanceof Produto) {
            ((Produto) removido).creditarEstoque(1);
        }
        return true;
    }

    public double calcularTotalCarrinho() {
        double total = 0;
        for (Vendavel item : carrinho) {
            total += item.calcularPrecoFinal();
        }
        return total;
    }

    public void emitirCupomFiscal() {
        System.out.println("\n========================================================");
        System.out.println("               DEVSTORE - CUPOM FISCAL");
        System.out.println("========================================================");

        if (carrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            System.out.println("========================================================");
            return;
        }

        for (int i = 0; i < carrinho.size(); i++) {
            Vendavel item = carrinho.get(i);
            System.out.printf("%d. %-30s R$ %9.2f%n",
                    i + 1, item.obterFicha(), item.calcularPrecoFinal());
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("TOTAL A PAGAR: R$ %.2f%n", calcularTotalCarrinho());
        System.out.println("========================================================");
    }

    public void finalizarVenda() {
        if (carrinho.isEmpty()) {
            System.out.println("Nao ha itens no carrinho.");
            return;
        }
        emitirCupomFiscal();
        carrinho.clear();
        System.out.println("Venda concluida com sucesso.");
    }

    public void cancelarVenda() {
        for (Vendavel item : carrinho) {
            if (item instanceof Produto) {
                ((Produto) item).creditarEstoque(1);
            }
        }
        int quantidade = carrinho.size();
        carrinho.clear();
        System.out.println("Venda cancelada. " + quantidade + " item(ns) devolvido(s) ao estoque.");
    }

    public int totalItensCarrinho() {
        return carrinho.size();
    }
}
