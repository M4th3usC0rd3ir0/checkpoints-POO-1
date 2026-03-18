package br.com.fiapride.main;

import br.com.fiapride.model.Veiculos;

public class Main {
    public static void main(String[] args) {
        Veiculos v1 = new Veiculos();
        v1.setDonoDoCarro("Carlos");
        v1.setPlacaDoCarro("ABC-1234");
        v1.setNivelGasolina(10);
        v1.aumentarNivelGasolina(50);
        v1.diminuirNivelGasolina(20);
        System.out.println("Dono: " + v1.getDonoDoCarro());
        System.out.println("Placa: " + v1.getPlacaDoCarro());
        System.out.println("Nível de Gasolina: " + v1.getNivelGasolina());
    }
}
