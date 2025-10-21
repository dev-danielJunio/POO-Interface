package org.example;

import org.example.ex04.Bicicleta;
import org.example.ex04.Carro;
import org.example.ex04.Moto;
import org.example.ex04.Veiculo;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<Veiculo>();
        veiculos.add(new Moto());
        veiculos.add(new Carro());
        veiculos.add(new Bicicleta());

        for(Veiculo veiculo : veiculos){
            veiculo.mover();
        }

    }
}