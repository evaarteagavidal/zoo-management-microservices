package cibertec.pe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Usuario;
import java.util.Optional;


public interface IUsuarioRepository extends JpaRepository<Usuario, Integer>{
	
	Optional <Usuario>findByEmail(String email);
}
