package com.mycompany.plantasvszombies.java;
public abstract class Zombies extends Entidad {

    private double velocidad;
    private double progreso;
    private double probabilidad;

    public Zombies(int v, int d, int x, int y, double vel, double p) {
        super(v, d, x, y);
        this.velocidad = vel;
        this.probabilidad = p;
    }

    public double getVelocidad() {
        return this.velocidad;
    }

    public void setVelocidad(double vel) {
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
        
        this.progreso = this.progreso + this.velocidad;
        if(this.getPosicionY() != 0){
            if(this.progreso >= 1){
                this.progreso = this.progreso -1;
                this.setPosicionY(getPosicionY() -1);
            }
        }
    }
}

