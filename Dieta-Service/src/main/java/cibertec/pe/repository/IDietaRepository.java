package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Dieta;

public interface IDietaRepository extends JpaRepository<Dieta, Integer> {
	
	List<Dieta> findByAnimalId(int animalId);
}
