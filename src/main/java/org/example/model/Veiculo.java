package org.example.model;

public class Veiculo {
    String placa;
    String marca;
    String modelo;
    String cor;
    Float velocMax;
    int qtdRodas;
    Motor motor;

    public Veiculo() {
        placa = "";
        marca = "";
        modelo = "";
        cor = "";
        velocMax = 0.0f;
        qtdRodas = 0;
        motor = new Motor();
    }

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }

    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }

    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCor() { return cor; }

    public void setCor(String cor) { this.cor = cor; }

    public Float getVelocMax() { return velocMax; }

    public void setVelocMax(Float velocMax) { this.velocMax = velocMax; }

    public int getQtdRodas() { return qtdRodas; }

    public void setQtdRodas(int qtdRodas) { this.qtdRodas = qtdRodas; }

    public Motor getMotor() { return motor; }

    public void setMotor(Motor motor) { this.motor = motor; }

    @Override
    public String toString() {
        return "Veiculo :" +
                "placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", cor='" + cor + '\'' +
                ", velocMax=" + velocMax +
                ", qtdRodas=" + qtdRodas +
                ", motor=" + motor;
    }
}
