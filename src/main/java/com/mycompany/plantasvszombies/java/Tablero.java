package com.mycompany.plantasvszombies.java;

import java.util.List;
import java.util.ArrayList;

public class Tablero {

    private int filas;
    private int columnas;

    private Plantas[][] plantas;
    private List<Zombies> zombies;

    public Tablero(int f, int c) {
        this.filas = f;
        this.columnas = c;

        this.plantas = new Plantas[f][c];
        this.zombies = new ArrayList<>();
    }

    public boolean colocarPlanta(Plantas planta) {
        int x = planta.getPosicionX();
        int y = planta.getPosicionY();

        if (x >= 0 && x < filas && y >= 0 && y < columnas) {
            if (plantas[x][y] == null) {
                plantas[x][y] = planta;
                return true;
            }
        }

        return false;
    }

    public void quitarPlanta(int x, int y) {
        if (x >= 0 && x < filas && y >= 0 && y < columnas) {
            plantas[x][y] = null;
        }
    }

    public void agregarZombie(Zombies zombie) {
        int x = zombie.getPosicionX();
        int y = zombie.getPosicionY();

        if (x >= 0 && x < filas && y >= 0 && y < columnas) {
            zombies.add(zombie);
        }
    }
    
    public List<Zombies> getZombies() {
        return zombies;
    }

    public void actualizar() {
        System.out.println("El tablero se actualiza");
        for (Zombies z : zombies){
            z.avanzar();
        }
    }
    
    public Plantas getPlanta(int fila, int col){
        return plantas[fila][col];
    }
    
    public int getFilas(){
        return this.filas;
    }
    
    public int getColumnas(){
        return this.columnas;
    }
}

