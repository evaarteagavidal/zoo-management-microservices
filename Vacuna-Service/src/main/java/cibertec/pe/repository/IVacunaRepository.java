package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Vacuna;

public interface IVacunaRepository extends JpaRepository<Vacuna, Integer> {
	
	List<Vacuna> findByFichaMedicaId(int fichaMedicaId);

}
