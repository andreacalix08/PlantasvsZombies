package com.mycompany.plantasvszombies.java;

public abstract class Entidad {

    private int vida;
    private int danio;
    private int posicionX;
    private int posicionY;

    public Entidad(int v, int d, int x, int y) {
        this.vida = v;
        this.danio = d;
        this.posicionX = x;
        this.posicionY = y;
    }

    public int getVida() {
        return this.vida;
    }

    public void setVida(int v) {
        this.vida = v;
    }

    public int getDanio() {
        return this.danio;
    }

    public void recibirDanio(int cantidad) {
        this.vida -= cantidad;

        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void atacar(Entidad objetivo) {
        objetivo.recibirDanio(this.danio);
    }
    	
    public int getPosicionX(){
        return this.posicionX;
    }
    public void setPosicionX(int x){
        this.posicionX = x;
    }
	
    public int getPosicionY(){
	return this.posicionY;
    }
    
    public void setPosicionY(int y) {
	this.posicionY = y;
    }
}

