package br.com.devstore.model;

import br.com.devstore.interfaces.Promocional;

public class Vestuario extends Produto implements Promocional {

    private String tamanho;
    private String cor;
    private double descontoPercentual;

    public Vestuario(int codigo, String nome, double precoBase,
                     int quantidadeEstoque, String tamanho, String cor) {
        super(codigo, nome, precoBase, quantidadeEstoque);
        this.tamanho = (tamanho != null && !tamanho.trim().isEmpty()) ? tamanho.trim() : "M";
        this.cor = (cor != null && !cor.trim().isEmpty()) ? cor.trim() : "Padrao";
        this.descontoPercentual = 0;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        if (tamanho != null && !tamanho.trim().isEmpty()) {
            this.tamanho = tamanho.trim();
        }
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        if (cor != null && !cor.trim().isEmpty()) {
            this.cor = cor.trim();
        }
    }

    public double getDescontoPercentual() {
        return descontoPercentual;
    }

    @Override
    public void aplicarDesconto(double porcentagem) {
        if (porcentagem >= 0 && porcentagem <= 50) {
            descontoPercentual = porcentagem;
        }
    }

    @Override
    public double calcularPrecoFinal() {
        double percentual = descontoPercentual;
        if (percentual == 0 && getQuantidadeEstoque() > 20) {
            percentual = 10;
        }
        return getPrecoBase() * (1 - percentual / 100.0);
    }

    @Override
    public String formatarParaArquivo() {
        return String.format("%d;VESTUARIO;%s;%.2f;%d;%s;%s;%.0f",
                getCodigo(), getNome(), getPrecoBase(), getQuantidadeEstoque(),
                tamanho, cor, descontoPercentual);
    }

    @Override
    public String obterFicha() {
        return super.obterFicha() + String.format(" | Tam: %-3s Cor: %-7s (Desc: %.0f%%)",
                tamanho, cor, descontoPercentual);
    }
}
