package cibertec.pe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Especie;

public interface IEspecieRepository extends JpaRepository<Especie, Integer> {

}
