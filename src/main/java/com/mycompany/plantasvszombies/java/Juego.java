
package com.mycompany.plantasvszombies.java;


import java.util.Random;

public class Juego {

    private int soles;
    private boolean terminado;
    private int ticks = 0;
    private Tablero tablero;
    private Random random = new Random();
    private boolean victoria;

    private static final int valorSol = 25;
    private static final int intervaloCielo = 10;
    private static final int duracionJuego = 120;

    private boolean[][] solesEnTablero;

    public Juego() {
        soles = 150;
        terminado = false;
        tablero = new Tablero(5, 9);
        solesEnTablero = new boolean[5][9];
    }

    public int getSoles() {
        return soles;
    }

    public void agregarSoles(int cantidad) {
        if (cantidad > 0) {
            soles += cantidad;
        }
    }

    public boolean gastarSoles(int cantidad) {
        if (cantidad >= 0 && soles >= cantidad) {
            soles -= cantidad;
            return true;
        }
        return false;
    }

    public boolean comprarPlanta(Plantas planta) {
        if (terminado) {
            return false;
        }

        int costo = planta.getCosto();

        if (soles < costo) {
            return false;
        }

        if (!tablero.colocarPlanta(planta)) {
            return false;
        }

        gastarSoles(costo);
        return true;
    }

    public void actualizarJuego() {
        if (terminado) {
            return;
        }

        ticks++;

        generarSoles();

        if (ticks > 20){
            if (ticks % 5 == 0) {
                tablero.agregarZombie(generarZombie());
            }
        }

        tablero.actualizar();

        if (tablero.hayDerrota()) {
            terminado = true;
        } else if (ticks >= this.duracionJuego){
            this.victoria = true;
            this.terminado = true;
        }
    }

    public Zombies generarZombie() {
        int fila = random.nextInt(tablero.getFilas());
        double numero = random.nextDouble();

        if (true) return new ZombieSaltador(fila, 8);
        
        if (numero < 0.60) {
            return new ZombieNormal(fila, 8);
        } else if (numero < 0.90) {
            return new ZombieCaracono(fila, 8);
        } else {
            return new ZombieSaltador(fila, 8);
        }
    }

    private void generarSoles() {
        // Un sol del cielo cada 10 segundos.
        if (ticks % intervaloCielo == 0) {
            int fila = random.nextInt(5);
            int columna = random.nextInt(9);

            solesEnTablero[fila][columna] = true;
        }

        // Los girasoles generan soles cada 24 segundos.
        for (int f = 0; f < tablero.getFilas(); f++) {
            for (int c = 0; c < tablero.getColumnas(); c++) {
                Plantas p = tablero.getPlanta(f, c);

                if (p instanceof Girasol) {
                    Girasol g = (Girasol) p;
                    g.actualizar();

                    if (g.generarSol()) {
                        solesEnTablero[f][c] = true;
                    }
                }
            }
        }
    }

    public boolean haySol(int fila, int columna) {
        return solesEnTablero[fila][columna];
    }

    public boolean recogerSol(int fila, int columna) {
        if (solesEnTablero[fila][columna]) {
            solesEnTablero[fila][columna] = false;
            agregarSoles(valorSol);
            return true;
        }

        return false;
    }

    public boolean verificarVictoria() {
        return this.victoria;
    }

    public boolean estaTerminado() {
        return terminado;
    }

    public Tablero getTablero() {
        return tablero;
    }
}

