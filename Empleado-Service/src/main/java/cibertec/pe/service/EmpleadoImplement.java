package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import cibertec.pe.model.Empleado;
import cibertec.pe.repository.IEmpleadoRepository;
import jakarta.jws.WebService;

@Component
@WebService
@Service
public class EmpleadoImplement implements IEmpleadoService{
	
	@Autowired
	private IEmpleadoRepository empleadoRepo;

	@Override
	public List<Empleado> listarEmpleados() {
		return empleadoRepo.findAll();
	}

	@Override
	public Optional<Empleado> buscarEmpelado(int id) {
		return empleadoRepo.findById(id);
	}

	@Override
	public Empleado crearEmpleado(Empleado empleado) {
		return empleadoRepo.save(empleado);
	}

	@Override
	public String editarEmpelado(int id, Empleado empleado) {
		Empleado emp = empleadoRepo.findById(id).get();
		if( emp != null) {
			emp.setNombre(empleado.getNombre());
			emp.setApellido(empleado.getApellido());
			emp.setCargo(empleado.getCargo());
			emp.setEspecialidad(empleado.getEspecialidad());
			emp.setTelefono(empleado.getTelefono());
			emp.setEstado(empleado.getEstado());
			emp.setEmail(empleado.getEmail());
			
			empleadoRepo.save(emp);
			return "Empleado Actualizado";
		}else
		return "Error";
	}

	@Override
	public String eliminarEmpelado(int id) {
		empleadoRepo.deleteById(id);
		if(empleadoRepo.existsById(id)) {
			empleadoRepo.deleteById(id);
	        return "Empleado eliminado correctamente";
	    } else {
	        return "El empleado no existe";
	    }
	}


}
