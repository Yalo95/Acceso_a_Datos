package Practica2_Tema2.controlador;

import Practica2_Tema2.dao.CategoriaDAO;
import Practica2_Tema2.modelo.Categoria;

import java.sql.SQLException;
import java.util.List;


public class CategoriaController {
    CategoriaDAO categoriaDAO = new CategoriaDAO();

    public List<Categoria> listar() throws SQLException{
        return categoriaDAO.listarTodos();
    }
    public void alta(String nombre) throws SQLException{
        categoriaDAO.insertar(new Categoria(0, nombre));
    }
    public Categoria buscar(int id) throws SQLException{

        Categoria categoria = categoriaDAO.buscarPorId(id);
        if (categoria == null){
            throw new IllegalArgumentException("No existe ninguna categoría con ese id");
        }
        return categoria;
    }
    public void modificar(int id, String nuevoNombre) throws SQLException{
        Categoria categoria = buscar(id);
        categoria.setNombre(nuevoNombre);
        categoriaDAO.actualizar(categoria);
    }
    public int contarVideojuegos(int id) throws SQLException{
        return categoriaDAO.contarVideojuegos(id);
    }
    public void eliminar(int id) throws SQLException{
        buscar(id);
        categoriaDAO.eliminar(id);
    }
}
