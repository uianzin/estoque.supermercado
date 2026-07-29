package service;

import dao.FornecedorDAO;
import model.Fornecedor;
import util.InputHelper;

import java.util.List;
import java.util.Scanner;

public class FornecedorService {

    private final FornecedorDAO fornecedorDAO;
    private final Scanner scanner;
    private final InputHelper input;

    public FornecedorService(Scanner scanner) {
        this.fornecedorDAO = new FornecedorDAO();
        this.scanner = scanner;
        this.input = new InputHelper(scanner);
    }

    public void cadastrarFornecedor() {
        try {
            System.out.println("\n--- CADASTRAR FORNECEDOR ---");

            String cnpj = input.lerStringObrigatorio("CNPJ: ");
            String razaoSocial = input.lerStringObrigatorio("Razão Social: ");
            String email = input.lerString("E-mail: ");
            String telefone = input.lerStringObrigatorio("Telefone: ");

            Fornecedor fornecedor = new Fornecedor(
                    cnpj,
                    razaoSocial,
                    email,
                    telefone
            );

            fornecedorDAO.inserir(fornecedor);

            System.out.println("Fornecedor cadastrado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    public void editarFornecedor() {

        try {

            System.out.println("\n--- EDITAR FORNECEDOR ---");

            String cnpj = input.lerStringObrigatorio("CNPJ do fornecedor: ");

            Fornecedor fornecedor = fornecedorDAO.buscarPorCnpj(cnpj);

            if (fornecedor == null) {
                System.out.println("Fornecedor não encontrado.");
                return;
            }

            String razaoSocial = input.lerString("Nova Razão Social (Enter para manter): ");
            if (!razaoSocial.isEmpty()) {
                fornecedor.setRazaoSocial(razaoSocial);
            }

            String email = input.lerString("Novo E-mail (Enter para manter): ");
            if (!email.isEmpty()) {
                fornecedor.setEmail(email);
            }

            String telefone = input.lerString("Novo Telefone (Enter para manter): ");
            if (!telefone.isEmpty()) {
                fornecedor.setTelefone(telefone);
            }

            fornecedorDAO.atualizar(fornecedor);

            System.out.println("Fornecedor atualizado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    public void excluirFornecedor() {

        try {

            System.out.println("\n--- EXCLUIR FORNECEDOR ---");

            String cnpj = input.lerStringObrigatorio("CNPJ do fornecedor: ");

            fornecedorDAO.excluir(cnpj);

        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    public void buscarFornecedor() {

        try {

            System.out.println("\n--- BUSCAR FORNECEDOR ---");

            String cnpj = input.lerStringObrigatorio("CNPJ do fornecedor: ");

            Fornecedor fornecedor = fornecedorDAO.buscarPorCnpj(cnpj);

            if (fornecedor != null) {

                System.out.println(fornecedor);

            } else {

                System.out.println("Fornecedor não encontrado.");

            }

        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    public void listarFornecedores() {

        try {

            System.out.println("\n--- LISTAR FORNECEDORES ---");

            List<Fornecedor> fornecedores = fornecedorDAO.listarTodos();

            if (fornecedores.isEmpty()) {

                System.out.println("Nenhum fornecedor cadastrado.");

                return;

            }

            for (Fornecedor f : fornecedores) {

                System.out.printf(
                        "CNPJ: %s | Razão Social: %s | Email: %s | Telefone: %s%n",
                        f.getCnpj(),
                        f.getRazaoSocial(),
                        f.getEmail(),
                        f.getTelefone()
                );

            }

        } catch (Exception e) {

            System.out.println("Erro inesperado: " + e.getMessage());

        }
    }

}