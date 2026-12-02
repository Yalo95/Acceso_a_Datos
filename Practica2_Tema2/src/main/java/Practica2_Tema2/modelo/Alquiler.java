package Practica2_Tema2.modelo;

import java.time.LocalDateTime;

public class Alquiler {
    private int idAlquiler;
    private int idVideojuego;
    private int idSocio;
    private LocalDateTime fechaAlquiler;

    public Alquiler(int idAlquiler, int idVideojuego, int idSocio, LocalDateTime fechaAlquiler) {
        this.idAlquiler = idAlquiler;
        this.idVideojuego = idVideojuego;
        this.idSocio = idSocio;
        this.fechaAlquiler = fechaAlquiler;
    }

    public int getIdAlquiler() {
        return idAlquiler;
    }

    public void setIdAlquiler(int idAlquiler) {
        this.idAlquiler = idAlquiler;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public LocalDateTime getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "idAlquiler=" + idAlquiler +
                ", idVideojuego=" + idVideojuego +
                ", idSocio=" + idSocio +
                ", fechaAlquiler=" + fechaAlquiler +
                '}';
    }
}
