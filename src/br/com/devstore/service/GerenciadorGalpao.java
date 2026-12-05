package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class GerenciadorGalpao {

    private final Produto[][] galpao;
    private final int totalCorredores;
    private final int totalPrateleiras;

    public GerenciadorGalpao(int corredores, int prateleiras) {
        totalCorredores = Math.max(1, corredores);
        totalPrateleiras = Math.max(1, prateleiras);
        galpao = new Produto[totalCorredores][totalPrateleiras];
    }

    public boolean alocarProduto(Produto p, int corredor, int prateleira) {
        if (!coordenadaValida(corredor, prateleira)) {
            System.out.println("Coordenadas fora dos limites do galpao.");
            return false;
        }
        if (galpao[corredor][prateleira] != null) {
            System.out.println("Posicao ja ocupada por: "
                    + galpao[corredor][prateleira].getNome());
            return false;
        }
        galpao[corredor][prateleira] = p;
        System.out.println("'" + p.getNome() + "' alocado no corredor "
                + corredor + ", prateleira " + prateleira);
        return true;
    }

    public boolean removerProdutoDoGalpao(int corredor, int prateleira) {
        if (!coordenadaValida(corredor, prateleira)) {
            System.out.println("Coordenadas invalidas para remocao.");
            return false;
        }
        if (galpao[corredor][prateleira] == null) {
            System.out.println("A posicao informada ja esta vazia.");
            return false;
        }
        Produto removido = galpao[corredor][prateleira];
        galpao[corredor][prateleira] = null;
        System.out.println("Produto '" + removido.getNome() + "' retirado do galpao.");
        return true;
    }

    public void exibirMapaVisual() {
        System.out.println("\n========================================================");
        System.out.println("          MAPA FISICO DE OCUPACAO DO GALPAO");
        System.out.println("========================================================");
        System.out.print("           ");
        for (int j = 0; j < totalPrateleiras; j++) {
            System.out.printf("Prat. %d   ", j);
        }
        System.out.println();
        System.out.println("--------------------------------------------------------");

        for (int i = 0; i < totalCorredores; i++) {
            System.out.printf("Corredor %d | ", i);
            for (int j = 0; j < totalPrateleiras; j++) {
                if (galpao[i][j] == null) {
                    System.out.print("[  Livre  ] ");
                } else {
                    System.out.printf("[X - %03d] ", galpao[i][j].getCodigo());
                }
            }
            System.out.println();
        }
        System.out.println("========================================================");
    }

    public void buscarLocalizacao(int codigo) {
        for (int i = 0; i < totalCorredores; i++) {
            for (int j = 0; j < totalPrateleiras; j++) {
                if (galpao[i][j] != null && galpao[i][j].getCodigo() == codigo) {
                    System.out.println("Produto '" + galpao[i][j].getNome()
                            + "' no corredor " + i + ", prateleira " + j);
                    return;
                }
            }
        }
        System.out.println("Nenhum produto com codigo " + codigo + " no galpao.");
    }

    public int contarOcupacaoPorCorredor(int corredor) {
        if (!coordenadaValida(corredor, 0)) {
            return -1;
        }
        int contador = 0;
        for (int j = 0; j < totalPrateleiras; j++) {
            if (galpao[corredor][j] != null) {
                contador++;
            }
        }
        return contador;
    }

    public void exibirRelatorioCapacidade() {
        int totalPosicoes = totalCorredores * totalPrateleiras;
        int ocupadas = 0;

        for (int i = 0; i < totalCorredores; i++) {
            ocupadas += contarOcupacaoPorCorredor(i);
        }

        System.out.println("\n--- RELATORIO DE CAPACIDADE DO GALPAO ---");
        System.out.println("Dimensao:          " + totalCorredores
                + " corredores x " + totalPrateleiras + " prateleiras");
        System.out.println("Capacidade total:  " + totalPosicoes);
        System.out.println("Posicoes ocupadas: " + ocupadas);
        System.out.println("Posicoes livres:   " + (totalPosicoes - ocupadas));
        System.out.printf("Taxa de ocupacao:  %.2f%%%n",
                (double) ocupadas / totalPosicoes * 100);
    }

    private boolean coordenadaValida(int corredor, int prateleira) {
        return corredor >= 0 && corredor < totalCorredores
                && prateleira >= 0 && prateleira < totalPrateleiras;
    }

    public int getTotalCorredores() {
        return totalCorredores;
    }

    public int getTotalPrateleiras() {
        return totalPrateleiras;
    }

    public Produto[][] getGalpao() {
        return galpao;
    }
}
