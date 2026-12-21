import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instanciando os objetos
        Administrador adminPadrao = new Administrador("admin", "123");
        SistemaAutenticacao auth = new SistemaAutenticacao();

        System.out.println("\n=================================================");
        System.out.println("BEM VINDO AO SISTEMA DE REGISTRO DE FUNCIONÁRIOS!");
        System.out.println("=================================================\n");

        // Executa o login
        boolean acessoLiberado = auth.equals(adminPadrao);

        if (acessoLiberado) {
            System.out.println("Carregando menu de registro de funcionários...");
            // Próximo passo: chamar o menu de funcionários aqui
            MenuFuncionarios menu = new MenuFuncionarios();
            menu.iniciar(scanner);
        }

        scanner.close();
    }
}
