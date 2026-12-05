# DevStore — Sistema Corporativo de Gestão de Estoque e Vendas

Projeto Integrador da disciplina de **Programação Orientada a Objetos I** do curso de Análise e Desenvolvimento de Sistemas.

**Aluno:** Edvanio Camargos de Oliveira Lemos
**Turma:** 23/2026 — NOTURNO
**Professor:** Raony Nascimento Nogueira

## Visão geral

A DevStore controla catálogo, mapa físico do galpão, ordenação, frente de caixa e persistência em arquivo de texto.

- Encapsulamento com atributos privados e setters validados
- Herança de `Produto` para `Eletronico` e `Vestuario`
- `Produto` abstrata, com os contratos `Vendavel` e `Promocional`
- Polimorfismo em `calcularPrecoFinal()`, sem `if-else` por tipo
- Matriz 2D para corredores e prateleiras, com mapa `[X - código]` e `[Livre]`
- Bubble Sort e Selection Sort implementados à mão, além de ordenação por `Comparator`
- Migração de vetor estático para `ArrayList<Produto>`
- Exceções próprias `EstoqueEsgotadoException` e `CodigoInvalidoException`
- Persistência com buffer e substituição atômica do arquivo

## Estrutura

```text
devstore/
├── .gitignore
├── README.md
├── dados/
│   └── estoque_devstore.txt
└── src/
    └── br/com/devstore/
        ├── exception/   CodigoInvalidoException, EstoqueEsgotadoException
        ├── interfaces/  Promocional, Vendavel
        ├── main/        PrincipalDevStore
        ├── model/       Produto, Eletronico, Vestuario
        ├── repository/  PersistenciaArquivo
        └── service/     CaixaDevStore, GerenciadorEstoque, GerenciadorGalpao, OrdenadorEstoque
```

## Como executar

Precisa do JDK 17 ou superior.

```
javac -d out src/br/com/devstore/exception/*.java src/br/com/devstore/interfaces/*.java src/br/com/devstore/model/*.java src/br/com/devstore/repository/*.java src/br/com/devstore/service/*.java src/br/com/devstore/main/*.java
java -cp out br.com.devstore.main.PrincipalDevStore
```

## Menu

```
1. Catálogo e Produtos
2. Galpão Físico (Matriz 2D)
3. Ordenação de Produtos
4. Caixa e PDV (Vendas)
5. Persistência em Arquivo
0. Sair
```

## Formato do arquivo

```
101;ELETRONICO;Fone Bluetooth;350.00;15;12
201;VESTUARIO;Camiseta Dev Java;89.90;30;G;Preta;15
```

Ordem dos campos: código, tipo, nome, preço base, quantidade, dados do tipo — garantia em meses para eletrônico; tamanho, cor e desconto para vestuário.

## Progresso dos módulos

| Módulo | O que foi feito | Commit |
|---|---|---|
| 01 | Subclasse Vestuario e busca por código no vetor | `feat: cria subclasse Vestuario e busca por codigo` |
| 02 | Matriz 2D do galpão com alocação e mapa visual | `feat: adiciona gerenciador do galpao` |
| 03 | Bubble Sort por código e Selection Sort por preço | `feat: adiciona algoritmos de ordenacao` |
| 04 | Preço final polimórfico em Eletronico e Vestuario | `feat: sobrescreve calculo de preco final` |
| 05 | Produto abstrata e interfaces Vendavel/Promocional | `refactor: torna Produto abstrata e cria interfaces` |
| 06 | Troca do vetor por ArrayList com remoção por código | `refactor: migra estoque para ArrayList` |
| 07 | Exceções de estoque esgotado e código inválido | `feat: cria excecoes de negocio` |
| 08 | Gravação e leitura em arquivo txt | `feat: adiciona persistencia em arquivo` |
| 09 | Menu integrado, frente de caixa e README | `feat: integra modulos no menu principal` |
