
package com.mycompany.plantasvszombies.java;

public class Girasol extends Plantas {

    private int tiempo;
    private int intervalo;

    public Girasol(int v, int x, int y) {
        super(v, 0, x, y, 50, 0, 0);
        this.tiempo = 0;
        this.intervalo = 24;
    }

    public void actualizar() {
        tiempo++;
    }

    public boolean generarSol() {
        if (tiempo >= intervalo) {
            tiempo = 0;
            return true;
        }

        return false;
    }
}