package Practica2_Tema2.vista;

import Practica2_Tema2.controlador.CategoriaController;
import Practica2_Tema2.modelo.Categoria;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class GestionCategorias {
    CategoriaController controller = new CategoriaController();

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
            controller.alta(nombreNuevaCategoria);
            EntradaDatos.getInstance().mostrarMensaje("Nueva categoría añadida correctamente.");
        } catch (SQLException | IllegalArgumentException e){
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
            Categoria c = controller.buscar(id);
            String nuevoNombre = EntradaDatos.getInstance().leerTexto("Nuevo nombre(actual: " + c.getNombre() +
                    ")");
            if (nuevoNombre == null) {
                return;
            } else {
                controller.modificar(id, nuevoNombre);
                EntradaDatos.getInstance().mostrarMensaje("La modificación de la categoría ha sido realizada con éxito");
            }
        }catch (SQLException | IllegalArgumentException e){
            EntradaDatos.getInstance().mostrarError("La categoría no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si la categoría tiene videojuegos, informa al usuario y pide confirmación antes de borrar
    private void eliminarCategorias() {
        listarCategorias(); //Para que el usuario vea los ids de las distintas categorias
        Integer idCategoriaEliminar = EntradaDatos.getInstance().leerEntero("Id de la categoría que desea eliminar");
        try{
            if (idCategoriaEliminar == null){
                return;
            }
            Categoria categoriaBorrar = controller.buscar(idCategoriaEliminar);
            int numeroVideojuegos = controller.contarVideojuegos(categoriaBorrar.getId());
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
            controller.eliminar(idCategoriaEliminar);
            EntradaDatos.getInstance().mostrarMensaje("Categoría " + categoriaBorrar.getNombre() + " eliminada con éxito.");
        } catch (SQLException | IllegalArgumentException e){
            EntradaDatos.getInstance().mostrarError("La categoria no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id y los nombres de las categorias.
    public void listarCategorias() {
        try {
            List<Categoria> categoriaList = controller.listar();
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
