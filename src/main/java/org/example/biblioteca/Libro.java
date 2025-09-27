package org.example.biblioteca;

public class Libro extends MaterialBiblioteca {
    private String genero;

    // Constructor sin parámetros
    public Libro() {
        super();
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, int año, String genero) {
        super(titulo, autor, año);
        this.genero = genero;
    }

    // Getter y setter
    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    // Sobrescritura del método mostrarInfo
    @Override
    public void mostrarInfo() {
        System.out.println("\n=== LIBRO ===");
        super.mostrarInfo();
        System.out.println("Género: " + genero);
    }
}
