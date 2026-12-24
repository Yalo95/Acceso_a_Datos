package Practica2_Tema2.vista;

import Practica2_Tema2.dao.CategoriaDAO;
import Practica2_Tema2.dao.VideojuegoDAO;
import Practica2_Tema2.modelo.Categoria;
import Practica2_Tema2.modelo.Videojuego;

import javax.swing.*;
import java.sql.SQLException;

import java.util.List;

public class GestionVideojuegos {

    VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
    CategoriaDAO categoriaDAO = new CategoriaDAO();

    public void mostrarMenu(){
        String[] opciones = {"Alta videojuegos", "Modificar videojuegos", "Eliminar videojuegos", "Listar videojuegos"};
        int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Videojuegos", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        switch (opcion) {
            case 0:
                altaVideojuegos();
                break;
            case 1:
                modificarVideojuegos();
                break;
            case 2:
                eliminarVideojuegos();
                break;
            case 3:
                listarVideojuegos();
                break;
        }
    }
    private void altaVideojuegos() {
        String tituloNuevoVideojuego = EntradaDatos.getInstance().leerTexto("Titulo del nuevo videojuego");
        String plataformaNuevoVideojuego = EntradaDatos.getInstance().leerTexto("Plataforma del nuevo videojuego");
        String desarrolladoraNuevoVideojuego = EntradaDatos.getInstance().leerTexto("Desarrolladora del nuevo videojuego");
        Integer categoriaNuevoVideojuego = EntradaDatos.getInstance().leerEntero("Categoría del nuevo videojuego"); //Integer porque el valor sí puede ser null, sino sería int

        if (tituloNuevoVideojuego == null || plataformaNuevoVideojuego == null || desarrolladoraNuevoVideojuego == null || categoriaNuevoVideojuego == null){
            return;
        }
        try{
            Categoria c = categoriaDAO.buscarPorId(categoriaNuevoVideojuego);
            if (c == null){
                EntradaDatos.getInstance().mostrarError("No existe ninguna categoría con ese id");
                return;
            }
            videojuegoDAO.insertar(new Videojuego(0, tituloNuevoVideojuego, plataformaNuevoVideojuego, desarrolladoraNuevoVideojuego, categoriaNuevoVideojuego));
            EntradaDatos.getInstance().mostrarMensaje("Nuevo videojuego añadido correctamente.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El videojuego no se pudo añadir correctamente: " + e.getMessage());
        }
    }
    private void modificarVideojuegos() {
        listarVideojuegos(); //Para que el usuario vea los ids de las distintos videojuegos
        Integer id = EntradaDatos.getInstance().leerEntero("Id del videojuego que quiera modificar");
        if (id == null){
            return; //Para asegurar que no se rompa el programa si el id introducido es null
        }
        try {
            Videojuego v = videojuegoDAO.buscarPorId(id);
            if (v == null) {
                EntradaDatos.getInstance().mostrarError("No existe ningún videojuego con ese id");
                return;
            }
            String tituloVideojuegoModificado = EntradaDatos.getInstance().leerTexto("Nuevo título(actual: " + v.getTitulo() + ")");
            String plataformaVideojuegoModificado = EntradaDatos.getInstance().leerTexto("Nueva plataforma(actual: " + v.getPlataforma() + ")");
            String desarrolladoraVideojuegoModificado = EntradaDatos.getInstance().leerTexto("Nueva desarrolladora(actual: " + v.getDesarrolladora() + ")");
            Integer categoriaVideojuegoModificado = EntradaDatos.getInstance().leerEntero("Nueva categoría(actual: " + v.getCategoria() + ")");

            if (tituloVideojuegoModificado == null || plataformaVideojuegoModificado == null || desarrolladoraVideojuegoModificado == null || categoriaVideojuegoModificado == null) {
                return;
            }
            Categoria c = categoriaDAO.buscarPorId(categoriaVideojuegoModificado);
            if (c == null){
                EntradaDatos.getInstance().mostrarError("No existe ninguna categoría con ese id");
                return;
            }
            v.setTitulo(tituloVideojuegoModificado);
            v.setPlataforma(plataformaVideojuegoModificado);
            v.setDesarrolladora(desarrolladoraVideojuegoModificado);
            v.setCategoria(categoriaVideojuegoModificado);
            videojuegoDAO.actualizar(v);
            EntradaDatos.getInstance().mostrarMensaje("La modificación del videojuego ha sido realizada con éxito");
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El videojuego no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si el videojuego tiene alquileres, informa al usuario y pide confirmación antes de borrar
    private void eliminarVideojuegos() {
        listarVideojuegos(); //Para que el usuario vea los ids de las distintos videojuegos
        Integer idVideojuegoEliminar = EntradaDatos.getInstance().leerEntero("Id del videojuego que desea eliminar");
        try{
            if (idVideojuegoEliminar == null){
                EntradaDatos.getInstance().mostrarError("Debe introducir el id del videojuego que quiere eliminar");
                return;
            }
            Videojuego videojuegoBorrar = videojuegoDAO.buscarPorId(idVideojuegoEliminar);
            if (videojuegoBorrar == null) {
                EntradaDatos.getInstance().mostrarError("No existe el videojuego que quiere eliminar");
                return;
            }
            int numeroAlquileres = videojuegoDAO.contarAlquileres(videojuegoBorrar.getId());
            boolean pregunta;
            if (numeroAlquileres > 0){
                pregunta = EntradaDatos.getInstance().confirmar("El videojuego " + videojuegoBorrar.getTitulo() + " tiene " + numeroAlquileres +
                        " alquileres. Se borrarán también ellos. ¿Continuar?");
            } else{
                pregunta = EntradaDatos.getInstance().confirmar("¿Está seguro que quiere eliminar el videojuego " + videojuegoBorrar.getTitulo() + "?");
            }
            if (!pregunta) { //Si no ha confirmado no hace nada
                return;
            }
            videojuegoDAO.eliminar(idVideojuegoEliminar);
            EntradaDatos.getInstance().mostrarMensaje(videojuegoBorrar.getTitulo() + " eliminado con éxito.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El videojuego no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id, titulos y demás datos de los videojuegos.
    public void listarVideojuegos() {
        try {
            List<Videojuego> videoJuegosList = videojuegoDAO.listarTodos();
            if (videoJuegosList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay videojuegos");
            }else {
                String datovideojuegos = "";
                for (int i = 0; i < videoJuegosList.size(); i++){
                    datovideojuegos += videoJuegosList.get(i).getId() + " - " + videoJuegosList.get(i).getTitulo() +
                            " - " + videoJuegosList.get(i).getPlataforma()  + " - " + videoJuegosList.get(i).getDesarrolladora() +
                            " - " + videoJuegosList.get(i).getCategoria() + "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + "\n" + datovideojuegos);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar los datos de los videojuegos: " + e.getMessage());
        }
    }
}
