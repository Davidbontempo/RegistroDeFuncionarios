import java.util.ArrayList;
import java.util.List;

public class Funcionario {
    private int id;
    private String nome;
    private Cargo cargo;
    private double salario;
    private List<RegistroPonto> registroPontos = new ArrayList<>();

    public Funcionario(int id, String nome, Cargo cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.registroPontos = new ArrayList<>();
    }

    // EXCLUI Estagiário da possibilidade de registro como funcionário
    public boolean podeRegistrarPonto() {
        return this.cargo != Cargo.ESTAGIARIO;
    }

    // Adiciona registro de ponto ao funcionário que possui ID
    public void adicionarRegistroPonto(RegistroPonto registro) {
        if (!podeRegistrarPonto()) {
            throw new IllegalStateException("Estagiários não possuem registro de ponto.");
        }
        this.registroPontos.add(registro);

    }

    // ========== Getters e Setters ===========
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Cargo getCargo() {
        return cargo;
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
