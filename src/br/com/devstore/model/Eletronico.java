package br.com.devstore.model;

public class Eletronico extends Produto {

    private int garantiaMeses;

    public Eletronico(int codigo, String nome, double precoBase,
                      int quantidadeEstoque, int garantiaMeses) {
        super(codigo, nome, precoBase, quantidadeEstoque);
        this.garantiaMeses = Math.max(0, garantiaMeses);
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses >= 0) {
            this.garantiaMeses = garantiaMeses;
        }
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() * 1.05;
    }

    @Override
    public String formatarParaArquivo() {
        return String.format("%d;ELETRONICO;%s;%.2f;%d;%d",
                getCodigo(), getNome(), getPrecoBase(), getQuantidadeEstoque(), garantiaMeses);
    }

    @Override
    public String obterFicha() {
        return super.obterFicha() + String.format(" | Garantia: %02d meses", garantiaMeses);
    }
}
