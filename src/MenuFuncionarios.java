import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuFuncionarios {
    private List<Funcionario> lista = new ArrayList<>();
    private int proximoId = 1;

    public void iniciar(Scanner scanner) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU DE REGISTRO DE FUNCIONÁRIOS ---");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
                System.out.println("[ERRO] Digite apenas números.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrar(scanner);
                    break;
                case 2:
                    listar();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("[AVISO] Opção invalida.");
            }
        }
    }

    private  void cadastrar(Scanner scanner) {
        System.out.println("Digite o nome do funcionário: ");
        String nome = scanner.nextLine();

        System.out.println("Cargo:");
        String cargo = scanner.nextLine();

        System.out.println("Salário: ");
        try {
            double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));
            lista.add(new Funcionario(proximoId++, nome, cargo, salario));
            System.out.println("[SUCESSO] Funcionártio registrado com sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Salário inválido. Cadastro cancelado.");
        }
    }

    private void listar() {
        System.out.println("\n --- LISTA DE FUNCIONÁRIOS ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
        } else {
            for (Funcionario funcionario : lista) {
                System.out.println(funcionario);
            }
        }
    }
}
