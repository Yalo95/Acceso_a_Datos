package Practica2_Tema2.vista;

import Practica2_Tema2.dao.SocioDAO;
import Practica2_Tema2.modelo.Socio;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class GestionSocios {

    SocioDAO socioDAO = new SocioDAO();

    public void mostrarMenu(){
        String[] opciones = {"Alta Socios", "Modificar Socios", "Eliminar Socios", "Listar Socios"};
        int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Socios", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        switch (opcion) {
            case 0:
                altaSocios();
                break;
            case 1:
                modificarSocios();
                break;
            case 2:
                eliminarSocios();
                break;
            case 3:
                listarSocios();
                break;
        }
    }
    private void altaSocios() {
        String nombreNuevoSocio = EntradaDatos.getInstance().leerTexto("Nombre del nuevo socio");
        String apellidoNuevoSocio = EntradaDatos.getInstance().leerTexto("Apellido del nuevo socio");
        if (nombreNuevoSocio == null || apellidoNuevoSocio == null){
            return;
        }
        try{
            socioDAO.insertar(new Socio(0, nombreNuevoSocio, apellidoNuevoSocio));
            EntradaDatos.getInstance().mostrarMensaje("Nuevo socio añadido correctamente.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo añadir correctamente: " + e.getMessage());
        }
    }
    private void modificarSocios() {
        listarSocios(); //Para que el usuario vea los ids de las distintos socios
        Integer id = EntradaDatos.getInstance().leerEntero("Id del socio que quiera modificar");
        if (id == null){
            return; //Para asegurar que no se rompa el programa si el id introducido es null
        }
        try {
            Socio s = socioDAO.buscarPorId(id);
            if (s == null) {
                EntradaDatos.getInstance().mostrarError("No existe ningún socio con ese id");
                return;
            }
            String nombreSocioModificado = EntradaDatos.getInstance().leerTexto("Nuevo nombre(actual: " + s.getNombre() + ")");
            String apellidoSocioModificado = EntradaDatos.getInstance().leerTexto("Nuevos apellidos(actual: " + s.getApellidos() + ")");
            if (nombreSocioModificado == null || apellidoSocioModificado == null) {
                return;
            } else {
                s.setNombre(nombreSocioModificado);
                s.setApellidos(apellidoSocioModificado);
                socioDAO.actualizar(s);
                EntradaDatos.getInstance().mostrarMensaje("La modificación del socio ha sido realizada con éxito");
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si el socio tiene alquileres, informa al usuario y pide confirmación antes de borrar
    private void eliminarSocios() {
        listarSocios(); //Para que el usuario vea los ids de las distintos socios
        Integer idSocioEliminar = EntradaDatos.getInstance().leerEntero("Id del socio que desea eliminar");
        try{
            if (idSocioEliminar == null){
                EntradaDatos.getInstance().mostrarError("Debe introducir el id del socio que quiere eliminar");
                return;
            }
            Socio socioBorrar = socioDAO.buscarPorId(idSocioEliminar);
            if (socioBorrar == null) {
                EntradaDatos.getInstance().mostrarError("No existe el socio que quiere eliminar");
                return;
            }
            int numeroAlquileres = socioDAO.contarAlquileres(socioBorrar.getId());
            boolean pregunta;
            if (numeroAlquileres > 0){
                pregunta = EntradaDatos.getInstance().confirmar("El socio " + socioBorrar.getNombre() + " tiene " + numeroAlquileres +
                        " alquileres. Se borrarán también ellos. ¿Continuar?");
            } else{
                pregunta = EntradaDatos.getInstance().confirmar("¿Está seguro que quiere eliminar el socio " + socioBorrar.getNombre() + "?");
            }
            if (!pregunta) { //Si no ha confirmado no hace nada
                return;
            }
            socioDAO.eliminar(idSocioEliminar);
            EntradaDatos.getInstance().mostrarMensaje("Socio " + socioBorrar.getNombre() + " eliminado con éxito.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id, nombres y apellidos de los socios.
    private void listarSocios() {
        try {
            List<Socio> sociosList = socioDAO.listarTodos();
            if (sociosList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay socios");
            }else {
                String datoSocios = "";
                for (int i = 0; i < sociosList.size(); i++){
                    datoSocios += sociosList.get(i).getId() + " - " + sociosList.get(i).getNombre() +
                            " - " + sociosList.get(i).getApellidos() + "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + "\n" + datoSocios);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar los datos de los socios: " + e.getMessage());
        }
    }

}
