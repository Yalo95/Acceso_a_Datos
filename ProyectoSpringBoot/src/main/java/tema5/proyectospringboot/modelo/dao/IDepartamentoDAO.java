package tema5.proyectospringboot.modelo.dao;

import org.springframework.data.repository.CrudRepository;
import tema5.proyectospringboot.modelo.entidades.Departamento;
import tema5.proyectospringboot.modelo.entidades.Sede;

import java.util.List;

public interface IDepartamentoDAO extends CrudRepository <Departamento, Integer>{

    List<Departamento> findByNomDepto(String nomDepto);//Actividad 5.1
    List<Departamento> findDepartamentosByNomDeptoAndIdSede_NomSede(String nomDepto, String idSedeNomSede);
    List<Departamento> findDepartamentosByIdSede(Sede idSede);

}
