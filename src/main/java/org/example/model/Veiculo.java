package org.example.model;

public abstract class Veiculo {
    private String placa;
    private String marca;
    private String modelo;
    private String cor;
    private Float velocMax;
    private int qtdRodas;
    private Motor motor;

    public Veiculo() {
        placa = "";
        marca = "";
        modelo = "";
        cor = "";
        velocMax = 0.0f;
        qtdRodas = 0;
        motor = new Motor();
    }

    public abstract float calcvel(float velocMax);

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }

    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }

    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCor() { return cor; }

    public void setCor(String cor) { this.cor = cor; }

    public Float getVelocMax() { return velocMax; }

    public final  void setVelocMax(Float velocMax) { this.velocMax = velocMax; }

    public int getQtdRodas() { return qtdRodas; }

    public void setQtdRodas(int qtdRodas) { this.qtdRodas = qtdRodas; }

    public Motor getMotor() { return motor; }

    public void setMotor(Motor motor) { this.motor = motor; }

}
