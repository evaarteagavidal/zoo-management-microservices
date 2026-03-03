package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Dieta;

@Service
public interface IDietaService {
	
	public List<Dieta> listarDieta();
	public Optional<Dieta> buscarDieta(int id);
	public Dieta crearDieta(Dieta dieta);
	public String editarDieta(int id, Dieta dieta);
	public String eliminarDieta(int id);
	
	public List<Dieta> listarDietaPorAnimal(int animalId);
	

}
