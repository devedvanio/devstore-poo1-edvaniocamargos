package br.com.devstore.main;

import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.repository.PersistenciaArquivo;
import br.com.devstore.service.CaixaDevStore;
import br.com.devstore.service.GerenciadorEstoque;
import br.com.devstore.service.GerenciadorGalpao;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class PrincipalDevStore {

    private static final String ARQUIVO_ESTOQUE = "dados/estoque_devstore.txt";
    private static final GerenciadorEstoque estoque = new GerenciadorEstoque();
    private static final GerenciadorGalpao galpao = new GerenciadorGalpao(3, 4);
    private static final CaixaDevStore caixa = new CaixaDevStore();
    private static final PersistenciaArquivo persistencia = new PersistenciaArquivo();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarDados();

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Opcao: ");
            try {
                switch (opcao) {
                    case 1: menuCatalogo(); break;
                    case 2: menuGalpao(); break;
                    case 3: menuOrdenacao(); break;
                    case 4: menuCaixa(); break;
                    case 5: menuPersistencia(); break;
                    case 0: System.out.println("\nEncerrando o DevStore."); break;
                    default: System.out.println("Opcao invalida.");
                }
            } catch (EstoqueEsgotadoException e) {
                System.out.println("Estoque insuficiente: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Erro na operacao: " + e.getMessage());
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n==============================================");
        System.out.println("        DEVSTORE - SISTEMA CORPORATIVO");
        System.out.println("==============================================");
        System.out.println("1. Catalogo e Produtos");
        System.out.println("2. Galpao Fisico (Matriz 2D)");
        System.out.println("3. Ordenacao de Produtos");
        System.out.println("4. Caixa e PDV (Vendas)");
        System.out.println("5. Persistencia em Arquivo");
        System.out.println("0. Sair");
        System.out.println("==============================================");
    }

    private static void menuCatalogo() {
        System.out.println("\n--- [CATALOGO DE PRODUTOS] ---");
        System.out.println("1. Listar catalogo completo");
        System.out.println("2. Cadastrar novo Eletronico");
        System.out.println("3. Cadastrar novo Vestuario");
        System.out.println("4. Buscar produto por codigo");
        System.out.println("5. Buscar produtos por nome");
        System.out.println("6. Aplicar desconto em Vestuario");
        System.out.println("7. Remover produto por codigo");
        System.out.println("0. Voltar");

        int op = lerInteiro("Opcao: ");
        switch (op) {
            case 1:
                estoque.listarEstoque();
                break;
            case 2:
                cadastrarEletronico();
                break;
            case 3:
                cadastrarVestuario();
                break;
            case 4:
                buscarPorCodigo();
                break;
            case 5:
                buscarPorNome();
                break;
            case 6:
                aplicarDescontoVestuario();
                break;
            case 7:
                removerProduto();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    private static void cadastrarEletronico() {
        System.out.println("\n[Novo Eletronico]");
        int codigo = lerInteiro("Codigo: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preco base (R$): ");
        int quantidade = lerInteiro("Quantidade em estoque: ");
        int garantia = lerInteiro("Garantia (meses): ");

        if (estoque.adicionarProduto(new Eletronico(codigo, nome, preco, quantidade, garantia))) {
            System.out.println("Eletronico cadastrado.");
        }
    }

    private static void cadastrarVestuario() {
        System.out.println("\n[Novo Vestuario]");
        int codigo = lerInteiro("Codigo: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preco base (R$): ");
        int quantidade = lerInteiro("Quantidade em estoque: ");
        String tamanho = lerTexto("Tamanho (P/M/G/GG): ");
        String cor = lerTexto("Cor: ");

        Vestuario v = new Vestuario(codigo, nome, preco, quantidade, tamanho, cor);
        if (estoque.adicionarProduto(v)) {
            System.out.println("Vestuario cadastrado.");
        }
    }

    private static void buscarPorCodigo() {
        Produto p = estoque.buscarPorCodigo(lerInteiro("Codigo: "));
        System.out.println(p != null ? p.obterFicha() : "Produto nao encontrado.");
    }

    private static void buscarPorNome() {
        List<Produto> encontrados = estoque.buscarPorNome(lerTexto("Termo: "));
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
        } else {
            for (Produto p : encontrados) {
                System.out.println(p.obterFicha());
            }
        }
    }

    private static void aplicarDescontoVestuario() {
        int codigo = lerInteiro("Codigo da peca: ");
        Produto p = estoque.buscarPorCodigo(codigo);

        if (p instanceof Vestuario) {
            Vestuario v = (Vestuario) p;
            v.aplicarDesconto(lerDouble("Desconto (0 a 50%): "));
            System.out.printf("Novo preco final: R$ %.2f%n", v.calcularPrecoFinal());
        } else if (p == null) {
            System.out.println("Produto nao encontrado.");
        } else {
            System.out.println("O produto selecionado nao e vestuario.");
        }
    }

    private static void removerProduto() {
        System.out.println(estoque.removerProduto(lerInteiro("Codigo a remover: "))
                ? "Produto removido." : "Produto nao encontrado.");
    }

    private static void menuGalpao() {
        System.out.println("\n--- [GALPAO FISICO 2D] ---");
        System.out.println("1. Exibir mapa de ocupacao");
        System.out.println("2. Alocar produto em [corredor][prateleira]");
        System.out.println("3. Retirar produto de [corredor][prateleira]");
        System.out.println("4. Localizar produto por codigo");
        System.out.println("5. Relatorio de capacidade");
        System.out.println("0. Voltar");

        int op = lerInteiro("Opcao: ");
        switch (op) {
            case 1:
                galpao.exibirMapaVisual();
                break;
            case 2:
                alocarNoGalpao();
                break;
            case 3:
                galpao.removerProdutoDoGalpao(lerInteiro("Corredor: "), lerInteiro("Prateleira: "));
                break;
            case 4:
                galpao.buscarLocalizacao(lerInteiro("Codigo do produto: "));
                break;
            case 5:
                galpao.exibirRelatorioCapacidade();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    private static void alocarNoGalpao() {
        Produto p = estoque.buscarPorCodigo(lerInteiro("Codigo do produto no estoque: "));
        if (p == null) {
            System.out.println("Produto nao cadastrado no catalogo.");
            return;
        }
        int corredor = lerInteiro("Corredor (0 a " + (galpao.getTotalCorredores() - 1) + "): ");
        int prateleira = lerInteiro("Prateleira (0 a " + (galpao.getTotalPrateleiras() - 1) + "): ");
        galpao.alocarProduto(p, corredor, prateleira);
    }

    private static void menuOrdenacao() {
        System.out.println("\n--- [ORDENACAO DE ESTOQUE] ---");
        System.out.println("1. Codigo (Bubble Sort)");
        System.out.println("2. Preco final (Selection Sort)");
        System.out.println("3. Nome (ordem alfabetica)");
        System.out.println("0. Voltar");

        int op = lerInteiro("Opcao: ");
        if (op == 0) {
            return;
        }
        long inicio = System.nanoTime();
        switch (op) {
            case 1: estoque.ordenarComBubbleSort(); break;
            case 2: estoque.ordenarComSelectionSort(); break;
            case 3: estoque.ordenarPorNome(); break;
            default:
                System.out.println("Opcao invalida.");
                return;
        }
        long fim = System.nanoTime();
        System.out.printf("Ordenado em %.4f ms.%n", (fim - inicio) / 1e6);
        estoque.listarEstoque();
    }

    private static void menuCaixa() throws EstoqueEsgotadoException {
        System.out.println("\n--- [CAIXA E PDV DEVSTORE] ---");
        System.out.println("1. Adicionar produto ao carrinho");
        System.out.println("2. Visualizar carrinho e subtotal");
        System.out.println("3. Emitir cupom fiscal e concluir venda");
        System.out.println("4. Cancelar venda e devolver ao estoque");
        System.out.println("0. Voltar");

        int op = lerInteiro("Opcao: ");
        switch (op) {
            case 1:
                adicionarAoCarrinho();
                break;
            case 2:
                caixa.emitirCupomFiscal();
                break;
            case 3:
                caixa.finalizarVenda();
                break;
            case 4:
                caixa.cancelarVenda();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    private static void adicionarAoCarrinho() throws EstoqueEsgotadoException {
        Produto p = estoque.buscarPorCodigo(lerInteiro("Codigo do produto: "));
        if (p == null) {
            System.out.println("Produto nao encontrado.");
            return;
        }
        caixa.adicionarAoCarrinho(p);
        System.out.println("1 unidade de '" + p.getNome() + "' adicionada ao carrinho.");
    }

    private static void menuPersistencia() {
        System.out.println("\n--- [PERSISTENCIA EM ARQUIVO] ---");
        System.out.println("1. Salvar catalogo em " + ARQUIVO_ESTOQUE);
        System.out.println("2. Carregar catalogo do arquivo");
        System.out.println("0. Voltar");

        int op = lerInteiro("Opcao: ");
        try {
            if (op == 1) {
                persistencia.salvarEstoque(estoque.getProdutos(), ARQUIVO_ESTOQUE);
                System.out.println(estoque.totalItens() + " produtos salvos.");
            } else if (op == 2) {
                List<Produto> lidos = persistencia.carregarEstoque(ARQUIVO_ESTOQUE);
                estoque.setProdutos(lidos);
                System.out.println(lidos.size() + " produtos carregados.");
                estoque.listarEstoque();
            }
        } catch (IOException e) {
            System.out.println("Erro no arquivo: " + e.getMessage());
        }
    }

    private static void inicializarDados() {
        Eletronico e1 = new Eletronico(101, "Fone Bluetooth", 350.00, 15, 12);
        Eletronico e2 = new Eletronico(102, "Monitor IPS 27", 1400.00, 6, 24);
        Eletronico e3 = new Eletronico(103, "Teclado Mecanico", 280.00, 20, 12);
        Vestuario v1 = new Vestuario(201, "Camiseta Dev Java", 89.90, 30, "G", "Preta");
        Vestuario v2 = new Vestuario(202, "Moletom Algoritmos", 220.00, 10, "GG", "Cinza");
        Vestuario v3 = new Vestuario(203, "Bone Clean Code", 55.00, 25, "U", "Azul");

        v1.aplicarDesconto(15);

        estoque.adicionarProduto(e1);
        estoque.adicionarProduto(e2);
        estoque.adicionarProduto(e3);
        estoque.adicionarProduto(v1);
        estoque.adicionarProduto(v2);
        estoque.adicionarProduto(v3);

        galpao.alocarProduto(e1, 0, 0);
        galpao.alocarProduto(e2, 0, 1);
        galpao.alocarProduto(e3, 0, 2);
        galpao.alocarProduto(v1, 1, 0);
        galpao.alocarProduto(v2, 1, 1);
    }

    private static int lerInteiro(String rotulo) {
        while (true) {
            System.out.print(rotulo);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }

    private static double lerDouble(String rotulo) {
        while (true) {
            System.out.print(rotulo);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numerico.");
            }
        }
    }

    private static String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }
}
