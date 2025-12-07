package org.example.model;

public final class Passeio extends Veiculo {
    private int qtdPassageiros;

    public Passeio() {
        this.qtdPassageiros = 0;
    }

    @Override
    public float calcvel(float velocMax) {
        return velocMax * 1000f;
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }
    public final void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

}
