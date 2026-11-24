
package com.mycompany.plantasvszombies.java;
public class ZombieSaltador extends Zombies {
    
    private boolean haSaltado;

    private int alcance;

    public ZombieSaltador(int x, int y) {
        super(100, 20, x, y, 0.7, 0.10);
        this.alcance = 2;
    }
    
    public boolean getHaSaltado(){
        return this.haSaltado;
    }

    public void saltar() {
        System.out.println("El Zombie Saltador salta " + this.alcance + " casillas");
        this.setPosicionY(Math.max(0, getPosicionY() - alcance));
        this.haSaltado = true;
    }
}
