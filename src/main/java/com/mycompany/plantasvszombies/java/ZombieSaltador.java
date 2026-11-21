
package com.mycompany.plantasvszombies.java;
public class ZombieSaltador extends Zombies {

    private int alcance;

    public ZombieSaltador(int x, int y) {
        super(100, 20, x, y, 0.7, 0.10);
        this.alcance = 2;
    }

    public void saltar() {
        System.out.println("El Zombie Saltador salta " + this.alcance + " casillas");
    }
}
