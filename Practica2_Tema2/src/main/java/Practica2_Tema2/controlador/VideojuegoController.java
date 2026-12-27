package Practica2_Tema2.controlador;

import Practica2_Tema2.dao.VideojuegoDAO;
import Practica2_Tema2.modelo.Videojuego;

import java.sql.SQLException;
import java.util.List;

public class VideojuegoController {

    VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
    CategoriaController categoriaController = new CategoriaController();

    public List<Videojuego> listar() throws SQLException {
        return videojuegoDAO.listarTodos();
    }
    public void alta(String titulo, String plataforma, String desarrolladora, int idCategoria) throws SQLException{
        categoriaController.buscar(idCategoria);
        videojuegoDAO.insertar(new Videojuego(0,titulo,plataforma,desarrolladora,idCategoria));
    }
    public Videojuego buscar(int id) throws SQLException{

        Videojuego videojuego = videojuegoDAO.buscarPorId(id);
        if (videojuego == null){
            throw new IllegalArgumentException("No existe ningun videojuego con ese id");
        }
        return videojuego;
    }
    public void modificar(int id, String titulo, String plataforma, String desarrolladora, int idCategoria) throws SQLException{
        Videojuego videojuego = buscar(id);
        categoriaController.buscar(idCategoria);

        videojuego.setTitulo(titulo);
        videojuego.setPlataforma(plataforma);
        videojuego.setDesarrolladora(desarrolladora);
        videojuego.setCategoria(idCategoria);
        videojuegoDAO.actualizar(videojuego);
    }
    public int contarAlquileres(int id) throws SQLException{
        return videojuegoDAO.contarAlquileres(id);
    }
    public void eliminar(int id) throws SQLException{
        buscar(id);
        videojuegoDAO.eliminar(id);
    }
}
