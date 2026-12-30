import DAO.GenericoDAO;
import entidades.Departamento;
import entidades.Empleado;
import entidades.Sede;
import conexion.JPAUtil;
import jakarta.persistence.PersistenceException;

import java.util.Scanner;

public class Menu {
    private static Scanner sc = new Scanner(System.in);
    private static GenericoDAO<Departamento> departamentoDAO = new GenericoDAO<Departamento>(Departamento.class);
    private static GenericoDAO<Empleado> empleadoDAO = new GenericoDAO<Empleado>(Empleado.class);
    private static GenericoDAO<Sede> sedeDAO = new GenericoDAO<Sede>(Sede.class);

    //Muestra el mensaje y devuelve lo que escribe el usuario
    private static String leerTexto(String mensaje){
        System.out.println(mensaje);
        return sc.nextLine().trim();
    }
    //Igual, pero repite hasta que se escriba un número
    private static int leerEntero(String mensaje){
        while(true){
            try{
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e){
                System.out.println("Escribe un número");
            }
        }
    }
    //Muestra todas las sedes y devuelve la elegida (null si no existe)
    private static Sede elegirSede() {
        for (Sede s : sedeDAO.listar()){
            System.out.println(s.getId() + " - " + s.getNomSede());
        }
        Sede sede = sedeDAO.buscar(leerEntero("Id de la sede: "));
        if (sede == null) {
            System.out.println("No existe esa sede");
        }
        return sede;
    }
    private static void sedes(){
        int opcion = leerEntero("1. Crear  2. Consultar  3. Modificar  4. Borrar: ");
        switch (opcion){
            case 1:
                Sede nueva = new Sede();
                nueva.setNomSede(leerTexto("Nombre: "));
                sedeDAO.insertar(nueva);
                System.out.println("Sede creada");
                break;
            case 2:
                Sede consultada = elegirSede();
                if (consultada != null) {
                    System.out.println("Sede: " + consultada.getNomSede() + "\nDepartamentos: ");
                    for (Departamento d : departamentoDAO.consultar("select d from Departamento d where d.idSede.id = ?1", consultada.getId())) {
                        System.out.println(" - " + d.getNomDepto());
                    }
                }
                break;
            case 3:
                Sede modificada = elegirSede();
                if (modificada != null) {
                    modificada.setNomSede(leerTexto("Nombre: "));
                    sedeDAO.actualizar(modificada);
                    System.out.println("Sede modificada con éxito");
                }
                break;
            case 4:
                Sede eliminada = elegirSede();
                if (eliminada != null) {
                    sedeDAO.eliminar(eliminada.getId());
                    System.out.println("Sede eliminada con éxito");
                }
                break;
        }
    }
    //****DEPARTAMENTOS****//
    //Muestra todos los departamentos y devuelve el elegido (null si no existe)
    private static Departamento elegirDepartamento() {
        for (Departamento d : departamentoDAO.listar()) {
            System.out.println(d.getId() + " - " + d.getNomDepto() + " (" + d.getIdSede().getNomSede() + ")");
        }
        Departamento departamento = departamentoDAO.buscar(leerEntero("Id del departamento: "));
        if (departamento == null) {
            System.out.println("No existe ese departamento");
        }
        return departamento;
    }
    private static void departamentos(){
        int opcion = leerEntero("1. Crear  2. Consultar  3. Modificar  4. Borrar: ");
        switch (opcion){
            case 1:
                Sede sede = elegirSede(); //Un departamento necesita una sede
                if (sede != null) {
                    Departamento nuevo = new Departamento();
                    nuevo.setNomDepto(leerTexto("Nombre: "));
                    nuevo.setIdSede(sede);
                    departamentoDAO.insertar(nuevo);
                    System.out.println("Departamento creado");
                }
                break;
            case 2: //Muestra el departamento y el dni y nombre de sus empleados
                Departamento consultado = elegirDepartamento();
                if (consultado != null) {
                    System.out.println("Departamento: " + consultado.getNomDepto() + "\nEmpleados: ");
                    for (Empleado e : empleadoDAO.consultar("select e from Empleado e where e.idDepto.id = ?1", consultado.getId())) {
                        System.out.println(" - " + e.getDni() + " " + e.getNomEmp());
                    }
                }
                break;
            case 3:
                Departamento modificado = elegirDepartamento();
                if (modificado != null) {
                    modificado.setNomDepto(leerTexto("Nuevo nombre: "));
                    departamentoDAO.actualizar(modificado);
                    System.out.println("Departamento modificado con éxito");
                }
                break;
            case 4:
                Departamento eliminado = elegirDepartamento();
                if (eliminado != null) {
                    departamentoDAO.eliminar(eliminado.getId());
                    System.out.println("Departamento eliminado con éxito");
                }
                break;
        }
    }

    //****EMPLEADOS****//
    //Muestra todos los empleados y devuelve el elegido (null si no existe)
    private static Empleado elegirEmpleado() {
        for (Empleado e : empleadoDAO.listar()) {
            System.out.println(e.getDni() + " - " + e.getNomEmp());
        }
        Empleado empleado = empleadoDAO.buscar(leerTexto("DNI del empleado: "));
        if (empleado == null) {
            System.out.println("No existe ese empleado");
        }
        return empleado;
    }
    private static void empleados(){
        int opcion = leerEntero("1. Crear  2. Consultar  3. Modificar  4. Borrar: ");
        switch (opcion){
            case 1:
                Departamento departamento = elegirDepartamento(); //Un empleado necesita un departamento
                if (departamento != null) {
                    Empleado nuevo = new Empleado();
                    nuevo.setDni(leerTexto("DNI: "));
                    nuevo.setNomEmp(leerTexto("Nombre: "));
                    nuevo.setIdDepto(departamento);
                    empleadoDAO.insertar(nuevo);
                    System.out.println("Empleado creado");
                }
                break;
            case 2: //Muestra el empleado, su departamento y su sede
                Empleado consultado = elegirEmpleado();
                if (consultado != null) {
                    System.out.println("Empleado: " + consultado.getNomEmp());
                    System.out.println("Departamento: " + consultado.getIdDepto().getNomDepto());
                    System.out.println("Sede: " + consultado.getIdDepto().getIdSede().getNomSede());
                }
                break;
            case 3:
                Empleado modificado = elegirEmpleado();
                if (modificado != null) {
                    modificado.setNomEmp(leerTexto("Nuevo nombre: "));
                    empleadoDAO.actualizar(modificado);
                    System.out.println("Empleado modificado con éxito");
                }
                break;
            case 4:
                Empleado eliminado = elegirEmpleado();
                if (eliminado != null) {
                    empleadoDAO.eliminar(eliminado.getDni());
                    System.out.println("Empleado eliminado con éxito");
                }
                break;
        }
    }

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = leerEntero("\n1. Sedes  2. Departamentos  3. Empleados  0. Salir: ");
            try{
                switch (opcion){
                    case 1:
                        sedes();
                        break;
                    case 2:
                        departamentos();
                        break;
                    case 3:
                        empleados();
                        break;
                }
            } catch (PersistenceException e){
                // Nombre o clave repetidos, o registro con otros asociados
                System.out.println("No se ha podido completar la operación: dato repetido o con registros asociados");
            }
        } while (opcion != 0);
        JPAUtil.cerrar(); //Libera la conexión al salir
    }
}
