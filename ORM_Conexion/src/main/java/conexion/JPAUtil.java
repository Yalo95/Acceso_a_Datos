package conexion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

// Gestiona la conexión con la BD usando el patrón Singleton: una sola fábrica para todo el programa
public class JPAUtil {
    // La fábrica de EntityManager. Es static para que haya una única copia compartida
    private static EntityManagerFactory emf;

    // Constructor privado: nadie puede hacer new JPAUtil() desde otra clase
    private JPAUtil(){}

    // Devuelve un EntityManager nuevo, que es el objeto con el que se opera en la BD
    public static EntityManager getEntityManager() {
        // Solo crea la fábrica la primera vez, porque es un proceso lento
        if (emf == null) {
            // ORM_CONEXION es el nombre de la unidad de persistencia de persistence.xml
            emf = Persistence.createEntityManagerFactory("ORM_CONEXION");
        }
        // La fábrica crea un EntityManager para cada operación
        EntityManager entityManager = emf.createEntityManager();
        return entityManager;
    }

    // Cierra la fábrica y libera las conexiones. Se llama una sola vez, al salir del programa
    public static void cerrar(){
        // Si no se llegó a crear, no hay nada que cerrar
        if (emf != null) {
            emf.close();
        }
    }
}