package Practica2_Tema2.vista;

import Practica2_Tema2.dao.AlquilerDAO;
import Practica2_Tema2.dao.SocioDAO;
import Practica2_Tema2.dao.VideojuegoDAO;
import Practica2_Tema2.modelo.Alquiler;
import Practica2_Tema2.modelo.Socio;
import Practica2_Tema2.modelo.Videojuego;

import javax.swing.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class GestionAlquileres {

    AlquilerDAO alquilerDAO = new AlquilerDAO();
    VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
    SocioDAO socioDAO = new SocioDAO();

    public void mostrarMenu(){
        String[] opciones = {"Alquiler", "Devolver alquiler", "Modificar alquiler", "Listar alquileres"};
        int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Alquileres", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        switch (opcion) {
            case 0:
                alquilar();
                break;
            case 1:
                devolverAlquiler();
                break;
            case 2:
                modificarAlquiler();
                break;
            case 3:
                listarAlquileres();
                break;
        }
    }
    private void alquilar() {

        try {
            new GestionSocios().listarSocios();
            Integer idSocio = EntradaDatos.getInstance().leerEntero("Id del socio");
            if (idSocio == null){
                return;
            }
            new GestionVideojuegos().listarVideojuegos();
            Integer idVideojuego = EntradaDatos.getInstance().leerEntero("Id del videojuego");
            if (idVideojuego == null){
                return;
            }
            Socio s = socioDAO.buscarPorId(idSocio);
            Videojuego v = videojuegoDAO.buscarPorId(idVideojuego);
            if (s == null || v == null){
                EntradaDatos.getInstance().mostrarError("El id del socio o del videojuego introducido no existe");
                return;
            } else if (videojuegoDAO.contarAlquileres(idVideojuego) > 0){
                EntradaDatos.getInstance().mostrarError("El videojuego " + v.getTitulo() + " introducido ya está alquilado");
                return;
            }else {
                alquilerDAO.insertar(new Alquiler(0,idVideojuego,idSocio, LocalDateTime.now()));
                EntradaDatos.getInstance().mostrarMensaje("El videojuego " + v.getTitulo() + " ha sido alquilado al socio: " + s.getNombre());
            }
        } catch (SQLException e) {
            EntradaDatos.getInstance().mostrarError("Ha ocurrido un error en la carga del alquiler " + e.getMessage());
        }
    }
    private void devolverAlquiler(){
        listarAlquileres();
        Integer idAlquiler = EntradaDatos.getInstance().leerEntero("Id del alquiler a devolver");
        if (idAlquiler == null){
            return;
        }
        try{
            Alquiler a = alquilerDAO.buscarPorId(idAlquiler);

            if (a == null){
                EntradaDatos.getInstance().mostrarError("No existe el alquiler introducido");
                return;
            }
            Videojuego v = videojuegoDAO.buscarPorId(a.getIdVideojuego());
            if (!EntradaDatos.getInstance().confirmar("¿Está seguro que quiere devolver el videojuego " + v.getTitulo() + "?")){
                return;
            }
            alquilerDAO.eliminar(idAlquiler);
            EntradaDatos.getInstance().mostrarMensaje(v.getTitulo() + " : Devolución registrada");
        } catch (SQLException e) {
            EntradaDatos.getInstance().mostrarError("Algo falló. La devolución no se pudo realizar con éxito " + e.getMessage());
        }
    }
    private void modificarAlquiler(){
        listarAlquileres(); //Para que el usuario vea los ids de las distintos alquileres
        Integer idAlquilerModificar = EntradaDatos.getInstance().leerEntero("Id del alquiler que quiera modificar");
        if (idAlquilerModificar == null){
            return;
        }
        try {
            Alquiler a = alquilerDAO.buscarPorId(idAlquilerModificar);
            if (a == null) {
                EntradaDatos.getInstance().mostrarError("No existe ningún alquiler con ese id");
                return;
            }
            new GestionSocios().listarSocios();
            Integer idSocioModificado = EntradaDatos.getInstance().leerEntero("Nuevo id del socio");
            if (idSocioModificado == null) {
                return;
            }
            Socio s = socioDAO.buscarPorId(idSocioModificado);
            if (s == null){
                EntradaDatos.getInstance().mostrarError("No existe ningun socio con ese id");
                return;
            }
            a.setIdSocio(idSocioModificado);
            alquilerDAO.actualizar(a);
            EntradaDatos.getInstance().mostrarMensaje("Alquiler modificado. Ahora pertenece a: " + s.getNombre());

        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    private void listarAlquileres(){

        try {
            List<Alquiler> alquilerList = alquilerDAO.listarTodos();
            if (alquilerList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay alquileres");
            }else {
                String datoalquileres = "";
                for (int i = 0; i < alquilerList.size(); i++){
                    datoalquileres += alquilerList.get(i).getIdAlquiler() + " - " + alquilerList.get(i).getIdVideojuego() +
                            " - " + alquilerList.get(i).getIdSocio()  + " - " + alquilerList.get(i).getFechaAlquiler() + "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + "\n" + datoalquileres);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar los datos de los alquileres: " + e.getMessage());
        }
    }
}
