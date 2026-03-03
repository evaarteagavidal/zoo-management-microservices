package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Especie;

@Service
public interface IEspecieService {
	
	public List<Especie> listarEspecies();
	public Optional<Especie> buscarEspecie(int id);
	public Especie crearEspecie(Especie especie);
	public String editarEspecie(int id, Especie especie);
	public String eliminarEspecie(int id);

}
