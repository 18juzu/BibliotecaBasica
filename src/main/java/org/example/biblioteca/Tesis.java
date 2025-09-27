package org.example.biblioteca;

public class Tesis extends MaterialBiblioteca {
    private String universidad;

    // Constructor sin parámetros
    public Tesis() {
        super();
    }

    // Constructor con parámetros
    public Tesis(String titulo, String autor, int año, String universidad) {
        super(titulo, autor, año);
        this.universidad = universidad;
    }

    // Getter y setter
    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    // Sobrescritura del método mostrarInfo
    @Override
    public void mostrarInfo() {
        System.out.println("\n=== TESIS ===");
        super.mostrarInfo();
        System.out.println("Universidad: " + universidad);
    }
}
