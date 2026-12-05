package br.com.devstore.service;

import br.com.devstore.model.Produto;

import java.util.Comparator;
import java.util.List;

public final class OrdenadorEstoque {

    private OrdenadorEstoque() {
    }

    public static void ordenarPorCodigoBubbleSort(Produto[] produtos, int total) {
        if (produtos == null || total <= 1) {
            return;
        }
        for (int i = 0; i < total - 1; i++) {
            boolean houveTroca = false;
            for (int j = 0; j < total - 1 - i; j++) {
                if (produtos[j].getCodigo() > produtos[j + 1].getCodigo()) {
                    Produto temp = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = temp;
                    houveTroca = true;
                }
            }
            if (!houveTroca) {
                break;
            }
        }
    }

    public static void ordenarPorPrecoSelectionSort(Produto[] produtos, int total) {
        if (produtos == null || total <= 1) {
            return;
        }
        for (int i = 0; i < total - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < total; j++) {
                if (produtos[j].calcularPrecoFinal() < produtos[indiceMenor].calcularPrecoFinal()) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                Produto temp = produtos[i];
                produtos[i] = produtos[indiceMenor];
                produtos[indiceMenor] = temp;
            }
        }
    }

    public static void ordenarPorCodigo(List<Produto> produtos) {
        produtos.sort(Comparator.comparingInt(Produto::getCodigo));
    }

    public static void ordenarPorPreco(List<Produto> produtos) {
        produtos.sort(Comparator.comparingDouble(Produto::calcularPrecoFinal));
    }

    public static void ordenarPorNome(List<Produto> produtos) {
        produtos.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));
    }
}
