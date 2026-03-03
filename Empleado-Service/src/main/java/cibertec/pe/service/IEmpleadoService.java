package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Empleado;

@Service
public interface IEmpleadoService {
	
	public List<Empleado> listarEmpleados();
	public Optional<Empleado> buscarEmpelado(int id);
	public Empleado crearEmpleado(Empleado empleado);
	public String editarEmpelado(int id, Empleado empleado);
	public String eliminarEmpelado(int id);
	

}
