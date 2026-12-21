import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuFuncionarios {
    private List<Funcionario> lista = new ArrayList<>();
    private int proximoId = 1;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public void iniciar(Scanner scanner) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU DE REGISTRO DE FUNCIONÁRIOS ---");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Registrar horas (Entrada/Saída)");
            System.out.println("4 - Consultar horas de um funcionário");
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
                case 3:
                    registrarHoras(scanner);
                    break;
                case 4:
                    consultarHoras(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Obrigado por usar o programa!");
                    break;
                default:
                    System.out.println("[AVISO] Opção invalida.");
            }
        }
    }

    private void cadastrar(Scanner scanner) {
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

    private Funcionario buscarPorId(int id) {
        for (Funcionario funcionario : lista) {
            if (funcionario.getId() == id) {
                return funcionario;
            }
        }
        return null;
    }

    private void registrarHoras(Scanner scanner) {
        if (lista.isEmpty()) {
            System.out.println("[AVISO] Cadastre um funcionário primeiro.");
            return;
        }

        try {
            System.out.println("Digite o ID do funcionário: ");
            int id = Integer.parseInt(scanner.nextLine());
            Funcionario func = buscarPorId(id);

            if (func == null) {
                System.out.println("[ERRO] Funcionário não encontrado.");
                return;
            }

            System.out.println("Dia (dd/MM/yyyy): ");
            LocalDate date = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);

            System.out.println("Horário de entrada (HH:mm): ");
            LocalTime time = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);

            System.out.println("Horário de saída (HH:mm): ");
            LocalTime saida = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);

            if (saida.isBefore(time)) {
                System.out.println("[ERRO] O horário de saída não pode ser anterior ao de entrada.");
                return;
            }

            func.adicionarPonto(new RegistroPonto(date, time, saida));
            System.out.println("[SUCESSO] Ponto registrado para " + func.getNome() + "!");

        } catch (NumberFormatException e) {
            System.out.println("[ERRO] ID inválido.");
        } catch (DateTimeParseException e) {
            System.out.println("[ERRO] Formato inválido! Use dd/MM/yyyy para data e HH:mm para hora.");
        }
    }

    private void consultarHoras(Scanner scanner) {
        try {
            System.out.println("Digite o ID do funcionário: ");
            int id = Integer.parseInt(scanner.nextLine());
            Funcionario func = buscarPorId(id);

            if (func == null) {
                System.out.println("[ERRO] Funcionário não encontrado.");
                return;
            }

            System.out.println("\n--- FOLHA DE PONTO: " + func.getNome().toUpperCase() + " ---");
            List<RegistroPonto> pontos = func.getRegistroPontos();
            if (pontos.isEmpty()) {
                System.out.println("Nenhum registro de horas encontrado.");
            } else {
                for (RegistroPonto p : pontos) {
                    System.out.println(p);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] ID inválido.");
        }
    }
}