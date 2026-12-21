public class Funcionario {
    private int id;
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(int id, String nome,  String cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Cargo: %s | Salário: R$ %.2f", id, nome, cargo, salario);
    }
}
