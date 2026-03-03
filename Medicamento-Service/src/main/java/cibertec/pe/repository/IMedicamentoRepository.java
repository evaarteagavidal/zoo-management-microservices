package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Medicamento;

public interface IMedicamentoRepository extends JpaRepository<Medicamento, Integer> {
	
	List<Medicamento> findByFichaMedicaId(Integer fichaMedicaId);

}
