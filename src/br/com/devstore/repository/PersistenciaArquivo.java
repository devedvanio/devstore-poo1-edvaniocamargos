package br.com.devstore.repository;

import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaArquivo {

    public void salvarEstoque(List<Produto> produtos, String caminhoArquivo) throws IOException {
        Path destino = Paths.get(caminhoArquivo);
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }

        Path temporario = Paths.get(caminhoArquivo + ".tmp");

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(temporario.toFile(), StandardCharsets.UTF_8))) {
            for (Produto p : produtos) {
                writer.write(p.formatarParaArquivo());
                writer.newLine();
            }
            writer.flush();
        }

        try {
            Files.move(temporario, destino,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public List<Produto> carregarEstoque(String caminhoArquivo) throws IOException {
        List<Produto> carregados = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);

        if (!arquivo.exists()) {
            return carregados;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numeroLinha++;
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                String[] partes = linha.split(";");
                if (partes.length < 5) {
                    System.out.println("[AVISO] Linha " + numeroLinha
                            + " corrompida (campos insuficientes): " + linha);
                    continue;
                }

                try {
                    int codigo = Integer.parseInt(partes[0].trim());
                    String tipo = partes[1].trim().toUpperCase();
                    String nome = partes[2].trim();
                    double preco = Double.parseDouble(partes[3].trim().replace(",", "."));
                    int quantidade = Integer.parseInt(partes[4].trim());

                    if ("ELETRONICO".equals(tipo)) {
                        int garantia = partes.length >= 6 ? Integer.parseInt(partes[5].trim()) : 12;
                        carregados.add(new Eletronico(codigo, nome, preco, quantidade, garantia));
                    } else if ("VESTUARIO".equals(tipo)) {
                        String tamanho = partes.length >= 6 ? partes[5].trim() : "M";
                        String cor = partes.length >= 7 ? partes[6].trim() : "Padrao";
                        Vestuario v = new Vestuario(codigo, nome, preco, quantidade, tamanho, cor);
                        if (partes.length >= 8) {
                            v.aplicarDesconto(Double.parseDouble(partes[7].trim()));
                        }
                        carregados.add(v);
                    } else {
                        System.out.println("[AVISO] Tipo desconhecido na linha "
                                + numeroLinha + ": " + tipo);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("[AVISO] Erro numerico na linha "
                            + numeroLinha + ": " + linha);
                }
            }
        }
        return carregados;
    }
}
