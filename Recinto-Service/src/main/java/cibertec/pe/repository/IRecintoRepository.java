package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Recinto;

public interface IRecintoRepository extends JpaRepository<Recinto, Integer> {

	List<Recinto> findByAnimalId(int animalId);
}
