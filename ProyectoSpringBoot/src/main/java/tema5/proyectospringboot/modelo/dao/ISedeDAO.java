package tema5.proyectospringboot.modelo.dao;

import org.springframework.data.repository.CrudRepository;
import tema5.proyectospringboot.modelo.entidades.Sede;

public interface ISedeDAO extends CrudRepository<Sede, Integer> {

}
