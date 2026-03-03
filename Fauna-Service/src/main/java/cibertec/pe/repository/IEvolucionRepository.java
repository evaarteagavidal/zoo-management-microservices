package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Evolucion;

public interface IEvolucionRepository extends JpaRepository<Evolucion, Integer> {
	
	List<Evolucion> findByAnimalId(int id);
	
	Evolucion findTopByAnimalIdOrderByFechaRegistroDesc(Integer animalId);

}
