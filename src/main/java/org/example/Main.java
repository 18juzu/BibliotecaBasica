package org.example;

import org.example.biblioteca.*;

public class Main {
    public static void main(String[] args) {
        // Crear array de MaterialBiblioteca
        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        // Crear instancias de cada tipo
        materiales[0] = new Libro("El Quijote", "Miguel de Cervantes", 1605, "Novela");
        materiales[1] = new Revista("National Geographic", "National Geographic Society", 2023, 256);
        materiales[2] = new Tesis("Inteligencia Artificial", "Juan Pérez", 2024, "Universidad Nacional");

        // Recorrer el array y mostrar la información de cada material
        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
        }
    }
}