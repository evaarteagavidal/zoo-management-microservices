package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Evolucion;

@Service
public interface IEvolucionService {

	public List<Evolucion> listarEvoluciones();
	public Optional<Evolucion> buscarEvolucion(int id);
	public Evolucion crearEvolucion(Evolucion evolucion);
	public String editarEvolucion(int id, Evolucion evolucion);
	public String eliminarEvolucion(int id);
	
	public List<Evolucion> listarEvolucionesPorAnimal(int id);
	
}
