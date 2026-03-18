package br.com.fiapride.model;

public class Veiculos {
    private String donoDoCarro;
    private String placaDoCarro;
    private int nivelGasolina;

    public String getDonoDoCarro() {
        return this.donoDoCarro;
    }

    public void setDonoDoCarro(String donoDoCarro) {
        this.donoDoCarro = donoDoCarro;
    }

    public String getPlacaDoCarro() {
        return this.placaDoCarro;
    }

    public void setPlacaDoCarro(String placaDoCarro) {
        this.placaDoCarro = placaDoCarro;
    }

    public int getNivelGasolina() {
        return this.nivelGasolina;
    }

    public void setNivelGasolina(int nivelGasolina) {
        if (nivelGasolina >= 0) {
            this.nivelGasolina = nivelGasolina;
        }

    }

    public void aumentarNivelGasolina(int v) {
        this.nivelGasolina += v;
    }

    public void diminuirNivelGasolina(int v) {
        this.nivelGasolina -= v;
    }
}
