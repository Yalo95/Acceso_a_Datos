package Practica2_Tema2.vista;

import Practica2_Tema2.dao.CategoriaDAO;
import Practica2_Tema2.modelo.Categoria;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class GestionCategorias {

    CategoriaDAO categoriaDAO = new CategoriaDAO();

    public void mostrarMenu(){
        String[] opciones = {"Alta Categorías", "Modificar Categorías", "Eliminar Categorías", "Listar Categorías"};
        int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Categorías", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        switch (opcion) {
            case 0:
                altaCategorias();
                break;
            case 1:
                modificarCategorias();
                break;
            case 2:
                eliminarCategorias();
                break;
            case 3:
                listarCategorias();
                break;
        }
    }
    private void altaCategorias() {
        String nombreNuevaCategoria = EntradaDatos.getInstance().leerTexto("Nombre de la nueva categoría");
        if (nombreNuevaCategoria == null){
            return;
        }
        try{
            categoriaDAO.insertar(new Categoria(0,nombreNuevaCategoria));
            EntradaDatos.getInstance().mostrarMensaje("Nueva categoría añadida correctamente.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoria no se pudo añadir correctamente: " + e.getMessage());
        }
    }
    private void modificarCategorias() {
        listarCategorias(); //Para que el usuario vea los ids de las distintas categorias
        Integer id = EntradaDatos.getInstance().leerEntero("Id de la categoría que quiera modificar");
        if (id == null){
            return; //Para asegurar que no se rompa el programa si el id introducido es null
        }
        try {
            Categoria c = categoriaDAO.buscarPorId(id);
            if (c == null) {
                EntradaDatos.getInstance().mostrarError("No existe ninguna categoría con ese id");
                return;
            }
            String nuevoNombre = EntradaDatos.getInstance().leerTexto("Nuevo nombre(actual: " + c.getNombre() +
                    ")");
            if (nuevoNombre == null) {
                return;
            } else {
                c.setNombre(nuevoNombre);
                categoriaDAO.actualizar(c);
                EntradaDatos.getInstance().mostrarMensaje("La modificación de la categoría ha sido realizada con éxito");
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoría no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si la categoría tiene videojuegos, informa al usuario y pide confirmación antes de borrar
    private void eliminarCategorias() {
        listarCategorias(); //Para que el usuario vea los ids de las distintas categorias
        Integer idCategoriaEliminar = EntradaDatos.getInstance().leerEntero("Id de la categoría que desea eliminar");
        try{
            if (idCategoriaEliminar == null){
                EntradaDatos.getInstance().mostrarError("Debe introducir el id de la categoría que quiere eliminar");
                return;
            }
            Categoria categoriaBorrar = categoriaDAO.buscarPorId(idCategoriaEliminar);
            if (categoriaBorrar == null) {
                EntradaDatos.getInstance().mostrarError("No existe la categoría que quiere eliminar");
                return;
            }
            int numeroVideojuegos = categoriaDAO.contarVideojuegos(categoriaBorrar.getId());
            boolean pregunta;
            if (numeroVideojuegos > 0){
                pregunta = EntradaDatos.getInstance().confirmar("La categoría " + categoriaBorrar.getNombre() + " tiene " + numeroVideojuegos +
                        " videojuegos. Se borrarán también ellos y sus alquileres. ¿Continuar?");
            } else{
                pregunta = EntradaDatos.getInstance().confirmar("¿Está seguro que quiere eliminar la categoría " + categoriaBorrar.getNombre() + "?");
            }
            if (!pregunta) { //Si no ha confirmado no hace nada
                return;
            }
            categoriaDAO.eliminar(idCategoriaEliminar);
            EntradaDatos.getInstance().mostrarMensaje("Categoría " + categoriaBorrar.getNombre() + " eliminada con éxito.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoria no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id y los nombres de las categorias.
    private void listarCategorias() {
        try {
            List<Categoria> categoriaList = categoriaDAO.listarTodos();
            if (categoriaList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay categorías");
            }else {
                String nombresCategorias = "";
                for (int i = 0; i < categoriaList.size(); i++){
                    nombresCategorias += categoriaList.get(i).getId() + " - " + categoriaList.get(i).getNombre() +
                            "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + nombresCategorias);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar las categorias: " + e.getMessage());
        }
    }
}
