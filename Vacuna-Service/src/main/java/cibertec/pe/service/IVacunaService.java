package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Vacuna;

@Service
public interface IVacunaService {
	
	public List<Vacuna> listarVacunas();
	public Optional<Vacuna> buscarVacuna(int id);
	public Vacuna crearVacuna(Vacuna vacuna);
	public String editarVacuna(int id, Vacuna vacuna);
	public String eliminarVacuna(int id);
	
	public List<Vacuna> listarVacunasPorFichaMedica(int fichaMedicaId);

}
