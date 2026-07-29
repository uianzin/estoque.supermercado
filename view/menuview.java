package view;

import dao.RelatorioDAO;
import service.*;

import java.util.List;
import java.util.Scanner;

public class MenuView {

    private final Scanner scanner;

    private final CategoriaService categoriaService;
    private final FornecedorService fornecedorService;
    private final ProdutoService produtoService;
    private final FuncionarioService funcionarioService;
    private final PrateleiraService prateleiraService;
    private final LoteService loteService;
    private final VendaService vendaService;
    private final MovimentacaoEstoqueService movimentacaoService;

    private final RelatorioDAO relatorioDAO;

    public MenuView() {

        scanner = new Scanner(System.in);

        categoriaService = new CategoriaService(scanner);
        fornecedorService = new FornecedorService(scanner);
        produtoService = new ProdutoService(scanner);
        funcionarioService = new FuncionarioService(scanner);
        prateleiraService = new PrateleiraService(scanner);
        loteService = new LoteService(scanner);
        vendaService = new VendaService(scanner);
        movimentacaoService = new MovimentacaoEstoqueService(scanner);

        relatorioDAO = new RelatorioDAO();
    }

    public void exibirMenuPrincipal() {

        int opcao;

        do {

            System.out.println("\n======================================");
            System.out.println("    SUPERMERCADO SMART");
            System.out.println(" Sistema de Controle de Estoque");
            System.out.println("======================================");
            System.out.println("1 - Categorias");
            System.out.println("2 - Fornecedores");
            System.out.println("3 - Produtos");
            System.out.println("4 - Funcionários");
            System.out.println("5 - Prateleiras");
            System.out.println("6 - Lotes");
            System.out.println("7 - Vendas");
            System.out.println("8 - Movimentações");
            System.out.println("9 - Relatórios");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = lerOpcao();

            switch (opcao) {

                case 1 -> menuCategorias();

                case 2 -> menuFornecedores();

                case 3 -> menuProdutos();

                case 4 -> menuFuncionarios();

                case 5 -> menuPrateleiras();

                case 6 -> menuLotes();

                case 7 -> menuVendas();

                case 8 -> menuMovimentacoes();

                case 9 -> menuRelatorios();

                case 0 -> System.out.println("Encerrando sistema...");

                default -> System.out.println("Opção inválida.");

            }

        } while (opcao != 0);

    }

    private int lerOpcao() {

        try {

            return Integer.parseInt(scanner.nextLine());

        } catch (Exception e) {

            return -1;

        }

    }

    private void menuCategorias() {

        System.out.println("\n----- CATEGORIAS -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuFornecedores() {

        System.out.println("\n----- FORNECEDORES -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuProdutos() {

        System.out.println("\n----- PRODUTOS -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuFuncionarios() {

        System.out.println("\n----- FUNCIONÁRIOS -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuPrateleiras() {

        System.out.println("\n----- PRATELEIRAS -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuLotes() {

        System.out.println("\n----- LOTES -----");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Editar");
        System.out.println("3 - Excluir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuVendas() {

        System.out.println("\n----- VENDAS -----");
        System.out.println("1 - Registrar Venda");
        System.out.println("2 - Buscar Venda");
        System.out.println("3 - Listar Vendas");
        System.out.println("0 - Voltar");

    }

    private void menuMovimentacoes() {

        System.out.println("\n----- MOVIMENTAÇÃO DE ESTOQUE -----");
        System.out.println("1 - Entrada");
        System.out.println("2 - Saída");
        System.out.println("3 - Ajuste");
        System.out.println("4 - Listar");
        System.out.println("0 - Voltar");

    }

    private void menuRelatorios() {

        System.out.println("\n----- RELATÓRIOS -----");
        System.out.println("1 - Produtos com estoque baixo");
        System.out.println("2 - Produtos próximos da validade");
        System.out.println("3 - Produtos vencidos");
        System.out.println("4 - Total vendido por produto");
        System.out.println("5 - Total vendido por categoria");
        System.out.println("6 - Produtos por fornecedor");
        System.out.println("7 - Histórico de movimentações");
        System.out.println("0 - Voltar");

    }

}