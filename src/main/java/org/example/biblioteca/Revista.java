package org.example.biblioteca;

public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;

    // Constructor sin parametros
    public Revista() {
        super();
    }

    // Constructor con parametros
    public Revista(String titulo, String autor, int anio, int numeroEdicion) {
        super(titulo, autor, anio);
        this.numeroEdicion = numeroEdicion;
    }

    // Getter y setter
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    // Sobrescritura del metodo mostrarInfo
    @Override
    public void mostrarInfo() {
        System.out.println("\n=== REVISTA ===");
        super.mostrarInfo();
        System.out.println("Numero de Edicion: " + numeroEdicion);
    }
}
