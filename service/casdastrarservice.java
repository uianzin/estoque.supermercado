package service;

import dao.CategoriaDAO;
import model.Categoria;
import util.InputHelper;

import java.util.List;
import java.util.Scanner;

public class CategoriaService {

    private final CategoriaDAO categoriaDAO;
    private final Scanner scanner;
    private final InputHelper input;

    public CategoriaService(Scanner scanner) {
        this.categoriaDAO = new CategoriaDAO();
        this.scanner = scanner;
        this.input = new InputHelper(scanner);
    }

    // ===========================
    // CADASTRAR
    // ===========================
    public void cadastrarCategoria() {

        try {

            System.out.println("\n===== CADASTRAR CATEGORIA =====");

            String nome = input.lerStringObrigatorio("Nome da categoria: ");
            String descricao = input.lerString("Descrição: ");

            Categoria categoria = new Categoria();

            categoria.setNome(nome);
            categoria.setDescricao(descricao);

            categoriaDAO.inserir(categoria);

            System.out.println("Categoria cadastrada com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro ao cadastrar categoria: " + e.getMessage());

        }

    }

    // ===========================
    // EDITAR
    // ===========================
    public void editarCategoria() {

        try {

            System.out.println("\n===== EDITAR CATEGORIA =====");

            int id = input.lerInt("ID da categoria: ");

            Categoria categoria = categoriaDAO.buscarPorId(id);

            if (categoria == null) {

                System.out.println("Categoria não encontrada.");

                return;

            }

            System.out.println("Categoria atual:");
            System.out.println("Nome: " + categoria.getNome());
            System.out.println("Descrição: " + categoria.getDescricao());

            String nome = input.lerString("Novo nome (ENTER para manter): ");

            if (!nome.isEmpty()) {

                categoria.setNome(nome);

            }

            String descricao = input.lerString("Nova descrição (ENTER para manter): ");

            if (!descricao.isEmpty()) {

                categoria.setDescricao(descricao);

            }

            categoriaDAO.atualizar(categoria);

            System.out.println("Categoria atualizada com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro ao editar categoria: " + e.getMessage());

        }

    }

    // ===========================
    // BUSCAR
    // ===========================
    public void buscarCategoria() {

        try {

            System.out.println("\n===== BUSCAR CATEGORIA =====");

            int id = input.lerInt("ID da categoria: ");

            Categoria categoria = categoriaDAO.buscarPorId(id);

            if (categoria == null) {

                System.out.println("Categoria não encontrada.");

                return;

            }

            System.out.println("----------------------------------");
            System.out.println("ID...........: " + categoria.getIdCategoria());
            System.out.println("Nome.........: " + categoria.getNome());
            System.out.println("Descrição....: " + categoria.getDescricao());
            System.out.println("----------------------------------");

        } catch (Exception e) {

            System.out.println("Erro ao buscar categoria: " + e.getMessage());

        }

    }

    // ===========================
    // LISTAR
    // ===========================
    public void listarCategorias() {

        try {

            System.out.println("\n===== LISTA DE CATEGORIAS =====");

            List<Categoria> categorias = categoriaDAO.listarTodos();

            if (categorias.isEmpty()) {

                System.out.println("Nenhuma categoria cadastrada.");

                return;

            }

            for (Categoria categoria : categorias) {

                System.out.printf(
                        "ID: %d | Nome: %s | Descrição: %s%n",
                        categoria.getIdCategoria(),
                        categoria.getNome(),
                        categoria.getDescricao()
                );

            }

        } catch (Exception e) {

            System.out.println("Erro ao listar categorias: " + e.getMessage());

        }

    }

    // ===========================
    // EXCLUIR
    // ===========================
    public void excluirCategoria() {

        try {

            System.out.println("\n===== EXCLUIR CATEGORIA =====");

            int id = input.lerInt("ID da categoria: ");

            Categoria categoria = categoriaDAO.buscarPorId(id);

            if (categoria == null) {

                System.out.println("Categoria não encontrada.");

                return;

            }

            categoriaDAO.excluir(id);

            System.out.println("Categoria excluída com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro ao excluir categoria: " + e.getMessage());

        }

    }

}