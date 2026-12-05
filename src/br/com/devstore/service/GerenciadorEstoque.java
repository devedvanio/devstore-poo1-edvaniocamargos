package br.com.devstore.service;

import br.com.devstore.model.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GerenciadorEstoque {

    private final List<Produto> produtos;

    public GerenciadorEstoque() {
        produtos = new ArrayList<>();
    }

    public boolean adicionarProduto(Produto produto) {
        if (produto == null) {
            return false;
        }
        if (buscarPorCodigo(produto.getCodigo()) != null) {
            System.out.println("Ja existe um produto com o codigo " + produto.getCodigo());
            return false;
        }
        return produtos.add(produto);
    }

    public boolean removerProduto(int codigo) {
        Produto p = buscarPorCodigo(codigo);
        return p != null && produtos.remove(p);
    }

    public Produto buscarPorCodigo(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public List<Produto> buscarPorNome(String termo) {
        List<Produto> encontrados = new ArrayList<>();
        if (termo == null || termo.trim().isEmpty()) {
            return encontrados;
        }
        String busca = termo.trim().toLowerCase();
        for (Produto p : produtos) {
            if (p.getNome().toLowerCase().contains(busca)) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    public void listarEstoque() {
        System.out.println("\n----------------- CATALOGO DEVSTORE -----------------");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p.obterFicha());
        }
        System.out.println("----------------------------------------------------");
        System.out.println("Total de itens distintos: " + produtos.size());
    }

    public void ordenarPorCodigo() {
        OrdenadorEstoque.ordenarPorCodigo(produtos);
    }

    public void ordenarPorNome() {
        OrdenadorEstoque.ordenarPorNome(produtos);
    }

    public void ordenarComBubbleSort() {
        Produto[] arr = produtos.toArray(new Produto[0]);
        OrdenadorEstoque.ordenarPorCodigoBubbleSort(arr, arr.length);
        produtos.clear();
        Collections.addAll(produtos, arr);
    }

    public void ordenarComSelectionSort() {
        Produto[] arr = produtos.toArray(new Produto[0]);
        OrdenadorEstoque.ordenarPorPrecoSelectionSort(arr, arr.length);
        produtos.clear();
        Collections.addAll(produtos, arr);
    }

    public List<Produto> getProdutos() {
        return Collections.unmodifiableList(produtos);
    }

    public void setProdutos(List<Produto> novos) {
        produtos.clear();
        if (novos != null) {
            produtos.addAll(novos);
        }
    }

    public int totalItens() {
        return produtos.size();
    }
}
