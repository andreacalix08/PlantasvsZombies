
package com.mycompany.plantasvszombies.java;

import java.util.Random;

public class Juego {

    private int soles;
    private boolean terminado;
    private int ticks = 0;
    private Tablero tablero;
    private Random random = new Random();
    private static final int valorSol = 25;          
    private static final int intervaloCielo = 10;    

    public Juego() {
        this.soles = 150;
        this.terminado = false;
        this.tablero = new Tablero(5, 9);
    }

    public int getSoles() {
        return this.soles;
    }

    public void agregarSoles(int cantidad) {
        if (cantidad > 0) {
            this.soles += cantidad;
        }
    }

    public boolean gastarSoles(int cantidad) {
        if (cantidad >= 0 && this.soles >= cantidad) {
            this.soles -= cantidad;
            return true;
        }

        return false;
    }

    public void iniciarJuego() {
        System.out.println("Iniciando Plantas vs Zombies");
        System.out.println("Soles disponibles: " + this.soles);
    }

    public void actualizarJuego() {
        ticks++;
        generarSoles();
        if (ticks % 5 == 0) {
            tablero.agregarZombie(generarZombie());
            System.out.println("Zombies en juego: " + tablero.getZombies().size());
        }
        
        this.tablero.actualizar();
    }

    public Zombies generarZombie() {
        int fila = random.nextInt(tablero.getFilas());
        double numero = random.nextDouble();

        if (numero < 0.60) {
            return new ZombieNormal(fila, 8);
        } else if (numero < 0.90) {
            return new ZombieCaracono(fila, 8);
        } else {
            return new ZombieSaltador(fila, 8);
        }
    }

    public boolean verificarVictoria() {
        return this.terminado;
    }
    
    public Tablero getTablero(){
        return this.tablero;
    }
    
    private void generarSoles(){
        if (ticks%intervaloCielo==0){
            agregarSoles(valorSol);
        }
        for(int f=0;f<tablero.getFilas();f++){
            for(int c=0;c<tablero.getColumnas();c++){
                Plantas p=tablero.getPlanta(f,c);
                if(p instanceof Girasol){
                    Girasol g=(Girasol)p;
                    g.actualizar();
                    if(g.generarSol()){
                        agregarSoles(valorSol);
                    }
                }
            }
        }
    }
}
