import java.util.Scanner;

public class SistemaAutentificacao {
    private static final int MAX_TENTATIVAS = 3;

    public boolean realizarLogin(Administrador admin, Scanner scanner) {
        int tentativas = 0;
        final int MAX_TENTATIVAS = 3;
        boolean autenticado = false;

        // Loop de autenticação
        while (tentativas < MAX_TENTATIVAS && !autenticado) {
            System.out.println("Digite o nome do usuário (administrador): ");
            String usuarioDigitado = scanner.nextLine();

            System.out.println("Senha: ");
            String senhaDigitada = scanner.nextLine();

            if (admin.autentificar(usuarioDigitado, senhaDigitada)) {
                System.out.println("\n[SUCESSO] Bem-vindo, " + admin.getUsuario() + "! Acesso liberado.\n");
                return true;
            }
                tentativas++;
                int restantes = MAX_TENTATIVAS - tentativas;
                System.out.println("\n[ERRO] Usuário ou senha inválidos.");
                if (restantes > 0) {
                    System.out.println("Tentativas restantes: " + restantes + "\n");
                }
            }

            System.out.println("\n[BLOQUEADO] Número máximo de tentativas excedido. Encerrando sistema.");
            return false;
        }
    }