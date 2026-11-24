package com.mycompany.plantasvszombies.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tablero {

    private int filas;
    private int columnas;
    private Plantas[][] plantas;
    private List<Zombies> zombies;
    private boolean[] podadoras;
    private boolean derrota;

    private int ticks = 0;

    public Tablero(int f, int c) {
        filas = f;
        columnas = c;
        plantas = new Plantas[f][c];
        zombies = new ArrayList<>();
        podadoras = new boolean[f];

        for (int i = 0; i < f; i++) {
            podadoras[i] = true;
        }
    }

    public boolean colocarPlanta(Plantas planta) {
        int f = planta.getPosicionX();
        int c = planta.getPosicionY();

        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            return false;
        }

        if (plantas[f][c] != null) {
            return false;
        }

        plantas[f][c] = planta;
        return true;
    }

    public void quitarPlanta(int f, int c) {
        if (f >= 0 && f < filas && c >= 0 && c < columnas) {
            plantas[f][c] = null;
        }
    }

    public Plantas getPlanta(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            return null;
        }
        return plantas[f][c];
    }

    public void agregarZombie(Zombies zombie) {
        int f = zombie.getPosicionX();
        int c = zombie.getPosicionY();

        if (f >= 0 && f < filas && c >= 0 && c < columnas) {
            zombies.add(zombie);
        }
    }

    public List<Zombies> getZombies() {
        return zombies;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public boolean tienePodadora(int fila) {
        return podadoras[fila];
    }

    public boolean hayDerrota() {
        return derrota;
    }

    public void actualizar() {
        if (derrota) {
            return;
        }

        ticks++;

        // Las plantas atacan cada 2 segundos.
        if (ticks % 2 == 0) {
            combatePlantas();
        }

        // Los zombies atacan o avanzan.
        combateZombies();

        // Eliminar zombies sin vida.
        zombies.removeIf(z -> !z.estaVivo());
    }

    private void combatePlantas() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {

                Plantas planta = plantas[f][c];

                if (planta == null || !planta.estaVivo()) {
                    continue;
                }

                if (planta instanceof Lanzaguisantes) {
                    Zombies objetivo = null;

                    // Buscar el zombie vivo más cercano
                    // a la derecha de la planta.
                    for (Zombies z : zombies) {
                        if (z.estaVivo()
                                && z.getPosicionX() == f
                                && z.getPosicionY() >= c) {

                            if (objetivo == null
                                    || z.getPosicionY()
                                    < objetivo.getPosicionY()) {
                                objetivo = z;
                            }
                        }
                    }

                    if (objetivo != null) {
                        planta.atacar(objetivo);
                        ((Lanzaguisantes) planta).disparar();
                    }
                }

                if (planta instanceof PlantaCarnivora) {
                    // Ataca solamente a zombies cercanos.
                    for (Zombies z : zombies) {
                        if (z.estaVivo()
                                && z.getPosicionX() == f
                                && z.getPosicionY() >= c
                                && z.getPosicionY() <= c + 1) {

                            planta.atacar(z);
                            ((PlantaCarnivora) planta).comer();
                            break;
                        }
                    }
                }
            }
        }
    }

    private void combateZombies() {
        Iterator<Zombies> it = zombies.iterator();

        while (it.hasNext()) {
            Zombies z = it.next();

            if (!z.estaVivo()) {
                it.remove();
                continue;
            }

            int f = z.getPosicionX();
            int c = z.getPosicionY();

            // Si está en la primera columna,
            // comprobar la podadora.
            if (c == 0 && plantas[f][0] == null) {
                if (activarPodadora(f)) {
                    it.remove();
                } else {
                    derrota = true;
                }
                continue;
            }
            
            if (z instanceof ZombieSaltador saltador) {
                if (saltador.getHaSaltado() == false){
                    if (c > 0 && plantas[f][c - 1] != null){
                        saltador.saltar();
                        continue;
                    }
                }
                
            }

            Plantas objetivo = plantas[f][c];

            // Revisar también la planta que está delante.
            if (objetivo == null && c > 0) {
                objetivo = plantas[f][c - 1];
            }

            if (objetivo != null && objetivo.estaVivo()) {
                z.atacar(objetivo);

                if (!objetivo.estaVivo()) {
                    quitarPlanta(
                        objetivo.getPosicionX(),
                        objetivo.getPosicionY()
                    );
                }
            } else {
                z.avanzar();

                // Comprobar la podadora después de avanzar.
                if (z.getPosicionY() == 0
                        && plantas[f][0] == null) {
                    if (activarPodadora(f)) {
                        it.remove();
                    } else {
                        derrota = true;
                    }
                }
            }
        }
    }

    private boolean activarPodadora(int fila) {
        if (!podadoras[fila]) {
            return false;
        }

        podadoras[fila] = false;

        // Eliminar todos los zombies de esa fila.
        for (Zombies z : zombies) {
            if (z.getPosicionX() == fila) {
                z.setVida(0);
            }
        }

        System.out.println(
            "Podadora activada en fila " + fila
        );

        return true;
    }
}


