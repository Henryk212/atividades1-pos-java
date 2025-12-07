package org.example.model;

public final class Carga extends Veiculo {

    private int cargaMax;

    private int tara;

    public Carga() {
        this.cargaMax = 0;
        this.tara = 0;
    }

    @Override
    public float calcvel(float velocMax) {
        return velocMax * 100000f;
    }

    public int getCargaMax() {
        return cargaMax;
    }
    public final void setCargaMax(int cargaMax) {
        this.cargaMax = cargaMax;
    }
    public int getTara() {
        return tara;
    }
    public final void setTara(int tara) {
        this.tara = tara;
    }
}
