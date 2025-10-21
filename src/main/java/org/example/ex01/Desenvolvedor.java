package org.example.ex01;

public class Desenvolvedor extends Funcionario{

    public Desenvolvedor(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    double calcularSalario() {
        return getSalarioBase();
    }
}
