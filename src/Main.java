import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instanciando os objetos
        Administrador adminPadrao = new Administrador("David", "123");
        SistemaAutentificacao auth = new SistemaAutentificacao();

        System.out.println("\n=================================================");
        System.out.println("BEM VINDO AO SISTEMA DE REGISTRO DE FUNCIONÁRIOS!");
        System.out.println("=================================================\n");

        // Executa o login
        boolean acessoLiberado = auth.realizarLogin(adminPadrao, scanner);

        if (acessoLiberado) {
            System.out.println("Carregando menu de registro de funcionários...");
            // Próximo passo: chamar o menu de funcionários aqui
            MenuFuncionarios menu = new MenuFuncionarios();
            menu.iniciar(scanner);
        }

        scanner.close();
    }
}
