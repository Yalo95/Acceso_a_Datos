package Practica2_Tema2.controlador;


import Practica2_Tema2.dao.SocioDAO;
import Practica2_Tema2.modelo.Socio;

import java.sql.SQLException;
import java.util.List;

public class SocioController {
    SocioDAO socioDAO = new SocioDAO();

    public List<Socio> listar() throws SQLException {
        return socioDAO.listarTodos();
    }
    public void alta(String nombre, String apellidos) throws SQLException{
        socioDAO.insertar(new Socio(0, nombre,apellidos));
    }
    public Socio buscar(int id) throws SQLException{

        Socio socio = socioDAO.buscarPorId(id);
        if (socio == null){
            throw new IllegalArgumentException("No existe ningun socio con ese id");
        }
        return socio;
    }
    public void modificar(int id, String nuevoNombre, String nuevoApellido) throws SQLException{
        Socio socio = buscar(id);
        socio.setNombre(nuevoNombre);
        socio.setApellidos(nuevoApellido);
        socioDAO.actualizar(socio);
    }
    public int contarAlquileres(int id) throws SQLException{
        return socioDAO.contarAlquileres(id);
    }
    public void eliminar(int id) throws SQLException{
        buscar(id);
        socioDAO.eliminar(id);
    }
}
