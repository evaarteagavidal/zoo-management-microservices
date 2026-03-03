package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Animal;

public interface IAnimalRepository extends JpaRepository<Animal, Integer> {
	
	List<Animal> findByEspecieId(int id);

}
