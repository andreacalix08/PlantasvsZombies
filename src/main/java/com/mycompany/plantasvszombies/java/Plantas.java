package com.mycompany.plantasvszombies.java;

public abstract class Plantas extends Entidad {

    private int costo;
    private int tiempoCarga;
    private int alcance;

    public Plantas(int v, int d, int x, int y, int c, int t, int a) {
        super(v, d, x, y);
        this.costo = c;
        this.tiempoCarga = t;
        this.alcance = a;
    }

    public int getCosto() {
        return this.costo;
    }

    public void setCosto(int c) {
        this.costo = c;
    }

    public int getTiempoCarga() {
        return this.tiempoCarga;
    }

    public void setTiempoCarga(int t) {
        this.tiempoCarga = t;
    }
}
