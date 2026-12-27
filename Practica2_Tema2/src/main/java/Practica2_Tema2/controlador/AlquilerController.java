package Practica2_Tema2.controlador;

import Practica2_Tema2.dao.AlquilerDAO;
import Practica2_Tema2.modelo.Alquiler;
import Practica2_Tema2.modelo.Socio;
import Practica2_Tema2.modelo.Videojuego;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class AlquilerController {
    AlquilerDAO alquilerDAO = new AlquilerDAO();
    SocioController socioController = new SocioController();
    VideojuegoController videojuegoController = new VideojuegoController();

    public List<Alquiler> listar() throws SQLException {
        return alquilerDAO.listarTodos();
    }
    public void alquilar(int idSocio, int idVideojuego) throws SQLException{
        Socio s = socioController.buscar(idSocio);
        Videojuego v = videojuegoController.buscar(idVideojuego);

        if (videojuegoController.contarAlquileres(idVideojuego) > 0){
            throw new IllegalArgumentException("El videojuego " + v.getTitulo() + " ya está alquilado");
        }
        alquilerDAO.insertar(new Alquiler(0, idVideojuego, idSocio, LocalDateTime.now()));
    }
    public Alquiler buscar(int idAlquiler) throws SQLException{

        Alquiler alquiler = alquilerDAO.buscarPorId(idAlquiler);
        if (alquiler == null){
            throw new IllegalArgumentException("No existe ningun alquiler con ese id");
        }
        return alquiler;
    }
    public void modificar(int idAlquiler, int idSocioNuevo) throws SQLException{
        Alquiler a = buscar(idAlquiler);
        socioController.buscar(idSocioNuevo);

        a.setIdSocio(idSocioNuevo);
        alquilerDAO.actualizar(a);
    }
    public void devolver(int idAlquiler) throws SQLException{
        buscar(idAlquiler);
        alquilerDAO.eliminar(idAlquiler);
    }
    public Socio buscarSocio(int id) throws SQLException{
        return socioController.buscar(id);
    }
    public Videojuego buscarVideojuego(int id) throws SQLException{
        return videojuegoController.buscar(id);
    }
}
