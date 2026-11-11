package com.mycompany.plantasvszombies.java;
public abstract class Zombies extends Entidad {

    private int velocidad;
    private double probabilidad;

    public Zombies(int v, int d, int x, int y, int vel, double p) {
        super(v, d, x, y);
        this.velocidad = vel;
        this.probabilidad = p;
    }

    public int getVelocidad() {
        return this.velocidad;
    }

    public void setVelocidad(int vel) {
        this.velocidad = vel;
    }

    public double getProbabilidad() {
        return this.probabilidad;
    }

    public void setProbabilidad(double p) {
        this.probabilidad = p;
    }

    public void avanzar() {
        System.out.println("El zombie avanza");
    }
}

