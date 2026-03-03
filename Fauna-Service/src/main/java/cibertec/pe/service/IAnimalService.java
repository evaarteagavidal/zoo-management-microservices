package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Animal;
import cibertec.pe.model.AnimalDetalle;
import cibertec.pe.model.AnimalRegistroCompleto;

@Service
public interface IAnimalService {
	
	public List<Animal> listarAnimales();
	public Optional<Animal> buscarAnimal(int id);
	public Animal crearAnimal(Animal animal);
	public String editarAnimal(int id, Animal animal);
	public String eliminarAnimal(int id);
	
	public List<Animal> listarAnimalesPorEspecie(int id);
	
	AnimalDetalle obtenerDetalleAnimal(Integer animalId);
	
	AnimalRegistroCompleto registrarCompleto(AnimalRegistroCompleto request);

}
