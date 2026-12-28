import java.util.ArrayList;
import java.util.List;

public class Funcionario {
    private int id;
    private String nome;
    private Cargo cargo;
    private double salario;
    private int horasExtrasUtilizadas;
    private List<RegistroPonto> registroPontos;

    public Funcionario(int id, String nome, Cargo cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.horasExtrasUtilizadas = 0;
        this.registroPontos = new ArrayList<>();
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

    // EXCLUI Estagiário da possibilidade de registro como funcionário
    public boolean podeRegistrarPonto() {
        return this.cargo != Cargo.ESTAGIARIO;
    }

    public int getHorasExtrasRestantes() {
        return cargo.getLimiteHorasExtras() - horasExtrasUtilizadas;
    }

    public void adicionarPonto(RegistroPonto registro, int horasExtrasNoDia) {
        this.registroPontos.add(registro);
        this.horasExtrasUtilizadas += horasExtrasNoDia;
    }

    public List<RegistroPonto> getRegistroPontos() {
        return registroPontos;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Cargo: %s | Salário: R$ %.2f", id, nome, cargo, salario);
    }
}
