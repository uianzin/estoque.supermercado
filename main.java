import database.DatabaseConnection;
import view.MenuView;

public class Main {

    public static void main(String[] args) {

        exibirArte();

        System.out.println("Iniciando Sistema de Controle de Estoque do Supermercado...\n");

        // Testa a conexão com o banco de dados
        if (DatabaseConnection.getConnection() == null) {
            System.err.println("Erro: Não foi possível conectar ao banco de dados.");
            System.err.println("Verifique se o PostgreSQL está em execução e se as credenciais estão corretas.");
            return;
        }

        System.out.println("Conectado ao banco de dados com sucesso!");

        // Inicia o menu principal
        MenuView menu = new MenuView();
        menu.exibirMenuPrincipal();

        // Fecha a conexão ao encerrar o sistema
        DatabaseConnection.closeConnection();

        System.out.println("Conexão encerrada.");
        System.out.println("Obrigado por utilizar o Sistema de Controle de Estoque!");
    }

    private static void exibirArte() {

        System.out.println(" ===========================================================");
        System.out.println(" |                                                         |");
        System.out.println(" |          SISTEMA DE CONTROLE DE ESTOQUE                 |");
        System.out.println(" |               SUPERMERCADO SMART                        |");
        System.out.println(" |                                                         |");
        System.out.println(" |               _______________________                  |");
        System.out.println(" |              |                     |                   |");
        System.out.println(" |              |   SUPERMERCADO      |                   |");
        System.out.println(" |              |_____________________|                   |");
        System.out.println(" |              | [] [] [] [] [] [] |                    |");
        System.out.println(" |              | [] [] [] [] [] [] |                    |");
        System.out.println(" |              |____________________|                    |");
        System.out.println(" |                   O          O                         |");
        System.out.println(" |                                                         |");
        System.out.println(" |     Bem-vindo ao Sistema de Controle de Estoque!        |");
        System.out.println(" ===========================================================");
        System.out.println();
    }
}