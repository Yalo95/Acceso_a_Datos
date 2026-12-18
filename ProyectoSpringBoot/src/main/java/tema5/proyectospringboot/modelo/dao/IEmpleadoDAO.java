package tema5.proyectospringboot.modelo.dao;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tema5.proyectospringboot.modelo.entidades.Empleado;

import java.util.List;

public interface IEmpleadoDAO extends CrudRepository<Empleado, String> {

    @Query("select e from Empleado e where e.nomEmp like %:patron%")//Para busqueda por parametros, con sql
    Empleado findByNomEmpleado(@Param("patron") String patron);


    List<Empleado> findAllByNomEmp(String nomEmp); //Busca todos los empleados a traves de su nombre. Es posible gracias a la implementacion del CrudRepository

    List<Empleado> findByNomEmpIgnoreCase(String nomEmp);
    List<Empleado> findByNomEmpStartingWith(String nomEmp);

    Empleado findEmpleadoByNomEmp(String nomEmp);
    List<Empleado> findEmpleadosByIdDepto_NomDepto(String idDeptoNomDepto); //Actividad 5.1
}
