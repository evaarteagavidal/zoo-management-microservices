package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import cibertec.pe.model.FichaMedica;
import cibertec.pe.model.FichaMedicaDetalle;
import cibertec.pe.model.FichaRegistroCompleto;


public interface IFichaMedicaService {
	
	public List<FichaMedica> listarFichasMedicas();
	public Optional<FichaMedica> buscarFichaMedica(int id);
	public FichaMedica crearFichaMedica(FichaMedica fichaMedica);
	public String editarFichaMedica(int id, FichaMedica fichaMedica);
	public String eliminarFichaMedica(int id);
	
	FichaMedicaDetalle obtenerFichaConAnimal(Integer fichaId);
	
	FichaRegistroCompleto registrarCompleto(FichaRegistroCompleto request);
	
}