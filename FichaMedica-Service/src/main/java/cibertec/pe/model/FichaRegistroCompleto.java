package cibertec.pe.model;

import java.util.List;

import cibertec.pe.entity.Medicamento;
import cibertec.pe.entity.Vacuna;

public class FichaRegistroCompleto {

    private FichaMedica fichaMedica;

    private List<Vacuna> vacunas;

    private List<Medicamento> medicamentos;

	public FichaMedica getFichaMedica() {
		return fichaMedica;
	}

	public void setFichaMedica(FichaMedica fichaMedica) {
		this.fichaMedica = fichaMedica;
	}

	public List<Vacuna> getVacunas() {
		return vacunas;
	}

	public void setVacunas(List<Vacuna> vacunas) {
		this.vacunas = vacunas;
	}

	public List<Medicamento> getMedicamentos() {
		return medicamentos;
	}

	public void setMedicamentos(List<Medicamento> medicamentos) {
		this.medicamentos = medicamentos;
	}
    
    

}