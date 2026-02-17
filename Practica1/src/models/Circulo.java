package models;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double calculaArea() {
        return Math.PI * radio * radio;
    }

    public double calculaPerimetro() {
        return Math.PI * radio;
    }

}
