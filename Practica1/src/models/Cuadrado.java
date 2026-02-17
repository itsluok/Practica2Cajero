package models;

public class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    public double calculaArea() {
        return lado * lado;
    }

    public double calculaPerimetro() {
        return lado * lado * lado * lado;
    }
}

