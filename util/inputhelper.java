package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {

    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    // ===========================
    // Inteiros
    // ===========================
    public int lerInt(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            try {

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Erro: Digite um número inteiro válido.");

            }

        }

    }

    // ===========================
    // Decimal
    // ===========================
    public double lerDouble(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            try {

                String valor = scanner.nextLine().trim().replace(",", ".");

                return Double.parseDouble(valor);

            } catch (NumberFormatException e) {

                System.out.println("Erro: Digite um valor numérico válido.");

            }

        }

    }

    // ===========================
    // Texto
    // ===========================
    public String lerString(String mensagem) {

        System.out.print(mensagem);

        return scanner.nextLine().trim();

    }

    // ===========================
    // Texto obrigatório
    // ===========================
    public String lerStringObrigatorio(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty()) {

                return texto;

            }

            System.out.println("Este campo é obrigatório.");

        }

    }

    // ===========================
    // Data
    // ===========================
    public LocalDate lerData(String mensagem) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {

            System.out.print(mensagem);

            try {

                return LocalDate.parse(scanner.nextLine().trim(), formato);

            } catch (DateTimeParseException e) {

                System.out.println("Data inválida. Utilize o formato dd/MM/yyyy.");

            }

        }

    }

    // ===========================
    // Sim ou Não
    // ===========================
    public boolean confirmar(String mensagem) {

        while (true) {

            System.out.print(mensagem + " (S/N): ");

            String resposta = scanner.nextLine().trim().toUpperCase();

            if (resposta.equals("S")) {

                return true;

            }

            if (resposta.equals("N")) {

                return false;

            }

            System.out.println("Digite apenas S ou N.");

        }

    }

    // ===========================
    // Opções de menu
    // ===========================
    public int lerOpcao(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            try {

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Opção inválida.");

            }

        }

    }

}