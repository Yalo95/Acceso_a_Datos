import entidades.Departamento;
import entidades.Empleado;
import entidades.Sede;
import jakarta.persistence.*;
import org.hibernate.exception.ConstraintViolationException;

public class Insertar {
    public static void main(String[] args) {
        EntityManagerFactory emf
                = Persistence.createEntityManagerFactory("ORM_CONEXION");
        EntityManager em
                = emf.createEntityManager();
        EntityTransaction tx
                = em.getTransaction();
        try
        {
            tx.begin();
            /*//SEDES
            Sede sede = new Sede();
            sede.setId(3);
            sede.setNomSede("Granada");
            em.persist(sede);

            Sede nuevasSedes = new Sede();
            nuevasSedes.setId(21);
            nuevasSedes.setNomSede("SEVILLA");
            em.persist(nuevasSedes);
            //DEPARTAMENTOS
            Departamento dept = new Departamento();
            dept.setId(1);
            dept.setNomDepto("Finanzas");
            dept.setIdSede(sede);
            em.persist(dept);

            Departamento nuevosDepartamentos = new Departamento();
            nuevosDepartamentos.setId(2);
            nuevosDepartamentos.setNomDepto("INVESTIGACIÓN Y DESARROLLO");
            nuevosDepartamentos.setIdSede(sede);
            em.persist(nuevosDepartamentos);

            Departamento recursos = new Departamento();
            recursos.setId(3);
            recursos.setNomDepto("RECURSOS HUMANOS");
            recursos.setIdSede(sede);
            em.persist(recursos);
            //EMPLEADOS
            Empleado emp = new Empleado();
            emp.setDni("12345670A");
            emp.setNomEmp("Jose");
            emp.setIdDepto(dept);
            em.persist(emp);

            Empleado amaya = new Empleado();
            amaya.setDni("12345645A");
            amaya.setNomEmp("Amaya");
            amaya.setIdDepto(nuevosDepartamentos);
            em.persist(amaya);

            Empleado Pedro = new Empleado();
            Pedro.setDni("12345672A");
            Pedro.setNomEmp("Pedro");
            Pedro.setIdDepto(nuevosDepartamentos);
            em.persist(Pedro);
            //ACTIVIDAD 3.1: 1 sede, 2 departamentos y 2 empleados.
            Sede malaga = new Sede();
            malaga.setId(10);
            malaga.setNomSede("Málaga");
            em.persist(malaga);

            Departamento ventas = new Departamento();
            ventas.setId(10);
            ventas.setNomDepto("Ventas");
            ventas.setIdSede(malaga);
            em.persist(ventas);

            Departamento informatica = new Departamento();
            informatica.setId(11);
            informatica.setNomDepto("Informática");
            informatica.setIdSede(malaga);
            em.persist(informatica);

            Empleado lucia = new Empleado();
            lucia.setDni("11111111A");
            lucia.setNomEmp("Lucía");
            lucia.setIdDepto(ventas);
            em.persist(lucia);

            Empleado carlos = new Empleado();
            carlos.setDni("22222222B");
            carlos.setNomEmp("Carlos");
            carlos.setIdDepto(informatica);
            em.persist(carlos);*/

            //Actividad 3.3 --- Valores únicos en la BD

            //PRUEBA1
            /*Sede sedeRepetida = new Sede();
            sedeRepetida.setId(50);
            sedeRepetida.setNomSede("Granada");
            em.persist(sedeRepetida);*/

            /*//PRUEBA2
            Sede granada = em.find(Sede.class, 3); //em.find() busca un registro por su clave primaria y te lo devuelve como objeto Java.
            //Buscamos en la BD la sede con id 3 (Granada). Si no existe, devuelve null
            Departamento deptRepetido = new Departamento();
            deptRepetido.setId(50);
            deptRepetido.setNomDepto("Finanzas");
            deptRepetido.setIdSede(granada);
            em.persist(deptRepetido);*/

            tx.commit();
            System.out.println("Datos creados correctamente");

            //Actividad 3.2 --- Capturar excepciones
            } catch(RollbackException e){ //Solo entra si falla el commit. Esta excepción dice que no se ha podido guardar, pero no aclara por qué.
            //Al hacer commit, JPA lanza una RollbackException, y dentro viene la causa real, que es de Hibernate.
            // Aquí miramos si esa causa es una restricción violada(como puede ser una clave duplicada): si lo es, se muestra un mensaje concreto; si no, uno general.
            if (e.getCause() instanceof ConstraintViolationException) { //Saca la excepción que lo provocó. Es el Caused by que se ve en consola
                //El instanceof pregunta "¿el motivo es una restricción violada?". Si no lo es, va al else y muestra un mensaje general.
                ConstraintViolationException causa = (ConstraintViolationException) e.getCause(); //Es una conversión de tipo (cast)
                System.err.println("No se han guardado los datos: ya existe un registro con esa clave o ese nombre.");
                System.err.println("Detalle: " + causa.getSQLException().getMessage());
            } else {
                System.err.println("Error al guardar los datos: " + e.getMessage());
            }
        } finally {
            if(tx.isActive()){
                tx.rollback();
            }
            em.close();
            emf.close();
        }
    }
}

