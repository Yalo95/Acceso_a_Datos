import entidades.Departamento;
import entidades.Empleado;
import entidades.Sede;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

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
            /*Sede sede
                    = new Sede();
            sede.setId(
                    3);
            sede.setNomSede("Granada");
            em.persist(sede);
            Departamento dept
                    = new Departamento();
            dept.setId(1);
            dept.setNomDepto("Finanzas");
            dept.setIdSede(sede);
            em.persist(dept);
            Empleado emp
                    = new Empleado();
            emp.setDni("12345670A");
            emp.setNomEmp("Jose");
            emp.setIdDepto(dept);
            em.persist(emp);
            tx.commit(); */

           /* tx.begin();
            Sede nuevasSedes = new Sede();
            nuevasSedes.setId(21);
            nuevasSedes.setNomSede("SEVILLA");
            em.persist(nuevasSedes); */
            Sede sedeExistente = em.find(Sede.class, 3); // Pon aquí el ID de la sede que ya tienes en la BD
            Departamento nuevosDepartamentos = new Departamento();
            nuevosDepartamentos.setId(2);
            nuevosDepartamentos.setNomDepto("INVESTIGACIÓN Y DESARROLLO");
           /* nuevosDepartamentos.setId(3);
            nuevosDepartamentos.setNomDepto("RECURSOS HUMANOS"); */
            nuevosDepartamentos.setIdSede(sedeExistente);
            em.persist(nuevosDepartamentos);

            /*Empleado amaya
                    = new Empleado();
            amaya.setDni("12345645A");
            amaya.setNomEmp("Amaya");
            amaya.setIdDepto(nuevosDepartamentos);*/
            Empleado Pedro
                    = new Empleado();
            Pedro.setDni("12345672A");
            Pedro.setNomEmp("Pedro");
            Pedro.setIdDepto(nuevosDepartamentos);
            //em.persist(amaya);
            em.persist(Pedro);
            tx.commit();

        }finally {
            if(tx.isActive()){
                tx.rollback();
            }
            em.close();
            emf.close();
        }
    }

}
