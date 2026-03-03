package cibertec.pe.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cibertec.pe.model.Empleado;
import cibertec.pe.service.IEmpleadoService;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoController {

	@Autowired
	private IEmpleadoService empleadoService;
	
	@GetMapping("/listarEmpleados")
	public List<Empleado> listarEmpleados(){
		return empleadoService.listarEmpleados();
	}
	
	@GetMapping("/findEmpleado/{id}")
	public Optional<Empleado> buscarEmpleado(@PathVariable int id){
		return empleadoService.buscarEmpelado(id);
	}
	
	@PostMapping("/createEmpleado")
	public Empleado crearEmpleado(@RequestBody Empleado empleado) {
		return empleadoService.crearEmpleado(empleado);
	}
	
	@PutMapping("/editEmpleado/{id}")
	public String editarEmpleado(@PathVariable int id, @RequestBody Empleado empleado) {
		return empleadoService.editarEmpelado(id, empleado);
	}
	
	@DeleteMapping("/deleteEmpleado/{id}")
	public String eliminarEmpleado(@PathVariable int id) {
		return empleadoService.eliminarEmpelado(id);
	}
	
	
}








