package DAO;

import conexion.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

//DAO genérico: T es la entidad con la que trabaja (Sede, Departamento o Empleado)
public class GenericoDAO <T> {
    // Guarda qué entidad es, porque find() necesita saber qué clase buscar
    private Class<T> clase;
    // Recibe la entidad al crear el DAO, p. ej. new GenericoDAO<>(Sede.class)
    public GenericoDAO(Class<T> clase) {
        this.clase = clase;
    }
    //Guarda un objeto nuevo en la BD
    public void insertar(T objeto){
        EntityManager em = JPAUtil.getEntityManager(); // Pide un EntityManager para esta operación
        EntityTransaction et = em.getTransaction(); // Obtiene la transacción: o se guarda todo o nada
        try {
            et.begin(); // Abre la transacción
            em.persist(objeto); // Prepara el objeto para guardarlo (equivale a un INSERT)
            et.commit(); // Confirma los cambios en la BD
        } finally { // Se ejecuta siempre, haya error o no
            if (et.isActive()) { // Si sigue abierta, es que algo falló antes de terminar
                et.rollback(); // Deshace los cambios
            }
            em.close(); // Cierra el EntityManager y libera la conexión
        }
    }
    public void actualizar(T objeto){//Guarda los cambios de un objeto que ya existe en la BD
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            em.merge(objeto); //Pasa los cambios del objeto a la BD (equivale a un UPDATE)
            et.commit();
        }finally{
            if (et.isActive()){
                et.rollback();
            }
            em.close();
        }
    }
    //Borra de la BD el objeto que tenga ese id
    public void eliminar(Object id){//Object porque el id puede ser un número (Sede) o un texto (DNI)
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            T object = em.find(clase,id); // Primero hay que buscarlo: remove() necesita el objeto, no el id
            em.remove(object); // Lo marca para borrarlo (equivale a un DELETE)
            et.commit();
        }finally{
            if (et.isActive()){
                et.rollback();
            }
            em.close();
        }
    }
    //Devuelve el objeto con ese id, o null si no existe
    public T buscar(Object id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            return em.find(clase,id); // Equivale a un SELECT por clave primaria. No modifica nada, así que no lleva transacción
        }finally{
            em.close(); // Se ejecuta aunque haya un return antes
        }
    }
    //Devuelve todos los registros de la entidad
    public List<T> listar(){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            //JPQL: consulta sobre la clase, no sobre la tabla. Con Sede queda "select o from Sede o"
            return em.createQuery("select o from " + clase.getSimpleName() + " o",clase).getResultList();
        }finally{
            em.close();
        }
    }
    //Ejecuta una consulta JPQL con un parámetro, p. ej. los departamentos de una sede
    public List<T> consultar(String jpql, Object valor){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            //setParameter(1, valor) sustituye el ? primero de la consulta por el valor recibido
            return em.createQuery(jpql,clase).setParameter(1,valor).getResultList();
        }finally{
            em.close();
        }
    }
}
