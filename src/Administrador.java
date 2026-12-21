//Responsável pelos atributos do administrador e pela regra que verifica se as credenciais batem.

public class Administrador {
    private String usuario;
    private String senha;

    public Administrador(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;
    }

    public String getUsuario() {
        return usuario;
    }

    // Método_ que encapsula a validação
    public boolean autentificar(String usuarioDigitado, String senhaDigitada) {
        return this.usuario.equals(usuarioDigitado) && this.senha.equals(senhaDigitada);
    }
}
