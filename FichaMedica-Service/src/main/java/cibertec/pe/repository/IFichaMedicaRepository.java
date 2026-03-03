package cibertec.pe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.FichaMedica;

public interface IFichaMedicaRepository extends JpaRepository<FichaMedica, Integer> {
	
	
}
