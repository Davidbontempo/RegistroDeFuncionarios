import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Funcionario {
    private int id;
    private String nome;
    private String cargo;
    private double salario;
    private List<RegistroPonto> registroPontos;

    public Funcionario(int id, String nome,  String cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.registroPontos = new ArrayList<>();
    }
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarPonto(RegistroPonto registro) {
        this.registroPontos.add(registro);
    }

    public List<RegistroPonto> getRegistroPontos() {
        return registroPontos;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Cargo: %s | Salário: R$ %.2f", id, nome, cargo, salario);
    }
}
