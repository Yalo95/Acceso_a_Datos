package Practica2_Tema2.modelo;

public class Videojuego {

    private int id;
    private String titulo;
    private String plataforma;
    private String desarrolladora;
    private int categoria;

    public Videojuego(int id, String titulo, String plataforma, String desarrolladora, int categoria) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.desarrolladora = desarrolladora;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getDesarrolladora() {
        return desarrolladora;
    }

    public void setDesarrolladora(String desarrolladora) {
        this.desarrolladora = desarrolladora;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", desarrolladora='" + desarrolladora + '\'' +
                ", categoria=" + categoria +
                '}';
    }
}