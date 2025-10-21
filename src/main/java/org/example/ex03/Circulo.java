package org.example.ex03;

public class Circulo extends FormaGeometrica implements Colorivel{
    private double raio;
    private String cor;

    public Circulo(double raio, String cor) {
        this.raio = raio;
        this.cor = cor;
    }

    @Override
    double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public void colorir(String cor) {
        this.cor = cor;
        System.out.println("O círculo foi colorido com a cor: " + getCor());
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
