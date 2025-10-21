package org.example.ex05;

public class ContaBancaria implements Autenticavel, Registravel{
    private double enviar;
    private double receber;
    private String senha;

    public ContaBancaria(double enviar, double receber, String senha) {
        this.enviar = enviar;
        this.receber = receber;
        this.senha = senha;
    }

    @Override
    public void autenticar(String senha) {
        if(this.senha == senha){
            System.out.println("Usuario autenticado!");
        }
    }

    @Override
    public void registrar() {
        System.out.println("Operação foi registrada!");
    }

    public double getEnviar() {
        return enviar;
    }

    public void setEnviar(double enviar) {
        this.enviar = enviar;
    }

    public double getReceber() {
        return receber;
    }

    public void setReceber(double receber) {
        this.receber = receber;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
