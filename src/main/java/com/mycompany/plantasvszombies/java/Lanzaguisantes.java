
package com.mycompany.plantasvszombies.java;

public class Lanzaguisantes extends Plantas {

    public Lanzaguisantes(int x, int y) {
        super(100, 20, x, y, 100, 2, 9);
    }

    public void disparar() {
        System.out.println("El Lanzaguisantes dispara un guisante");
    }
}
