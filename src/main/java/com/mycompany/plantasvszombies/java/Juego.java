
package com.mycompany.plantasvszombies.java;

import java.util.Random;

public class Juego {

    private int soles;
    private boolean terminado;
    private Tablero tablero;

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
        this.tablero.actualizar();
    }

    public Zombies generarZombie() {
        Random random = new Random();
        double numero = random.nextDouble();

        if (numero < 0.60) {
            return new ZombieNormal(0, 8);
        } else if (numero < 0.90) {
            return new ZombieCaracono(0, 8);
        } else {
            return new ZombieSaltador(0, 8);
        }
    }

    public boolean verificarVictoria() {
        return this.terminado;
    }
}
