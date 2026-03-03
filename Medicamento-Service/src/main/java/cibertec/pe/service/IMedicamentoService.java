package cibertec.pe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cibertec.pe.model.Medicamento;

@Service
public interface IMedicamentoService {
	
	public List<Medicamento> listarMedicamentos();
	public Optional<Medicamento> buscarMedicamento(int id);
	public Medicamento crearMedicamento(Medicamento medicamento);
	public String editarMedicamento(int id, Medicamento medicamento);
	public String eliminarMedicamento(int id);
	
	public List<Medicamento> listarMedicamentosPorFichaMedica(Integer fichaMedicaId);

}
