package tema5.proyectospringboot.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tema5.proyectospringboot.modelo.dao.IEmpleadoDAO;
import tema5.proyectospringboot.modelo.entidades.Empleado;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api-rest/empleados")
public class ControladorEmpleado {

    @Autowired //inyección de dependencia: por tanto, será inicializado
    IEmpleadoDAO empleadosDAO; //creando Spring automáticamente su instancia
    // Tipo de solicitud HTTP --> GET
    @GetMapping //endpoint para buscar todos
    public List<Empleado> buscarEmpleados(){
        return (List<Empleado>) empleadosDAO.findAll();
    }
    @GetMapping("/{id}") //endpoint para buscar un empleado por dni
    public ResponseEntity<Empleado> buscarEmpleadoPorId(@PathVariable(value = "id") String dni){
        Optional<Empleado> empleado = empleadosDAO.findById(dni);
        if (empleado.isPresent())
            return ResponseEntity.ok().body(empleado.get()); // HTTP 200 OK
        else return ResponseEntity.notFound().build(); // HTTP 404
    }
    // Tipo de solicitud HTTP --> POST
    @Validated
    @PostMapping("/alta") //endpoint para añadir un nuevo empleado
    public Empleado guardarEmpleado(@Validated @RequestBody Empleado empleado){
        return empleadosDAO.save(empleado); // da error si ya existe
    }
}
