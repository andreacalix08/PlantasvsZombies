
package com.mycompany.plantasvszombies.java;

public class PlantaCarnivora extends Plantas {

    public PlantaCarnivora(int x, int y) {
        super(100, 100, x, y, 150, 5, 1);
    }

    public void comer() {
        System.out.println("La Planta Carnivora se come un zombie");
    }
}