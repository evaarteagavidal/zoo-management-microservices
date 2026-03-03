package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Recinto;

@Service
public interface IRecintoService {
	
	public List<Recinto> listRecintos();
	public Optional<Recinto> findRecinto(int id);
	public Recinto crearRecinto(Recinto recinto);
	public String editarRecinto(int id, Recinto recinto);
	public String eliminarRecinto(int id);

	public List<Recinto> listarRecintoPorAnimal(int animalId);
}
