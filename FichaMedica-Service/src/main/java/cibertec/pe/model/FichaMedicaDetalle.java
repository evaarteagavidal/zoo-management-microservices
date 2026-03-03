package cibertec.pe.model;

import java.util.List;

import cibertec.pe.entity.AnimalDetalle;
import cibertec.pe.entity.Empleado;
import cibertec.pe.entity.Medicamento;
import cibertec.pe.entity.Vacuna;

public class FichaMedicaDetalle {

    private FichaMedica fichaMedica;
    private AnimalDetalle animalDetalle;
    private List<Vacuna> vacuna;
    private List<Medicamento> medicamento;	
    private Empleado empleado;

    public FichaMedica getFichaMedica() {
        return fichaMedica;
    }

    public void setFichaMedica(FichaMedica fichaMedica) {
        this.fichaMedica = fichaMedica;
    }

    public AnimalDetalle getAnimalDetalle() {
        return animalDetalle;
    }

    public void setAnimalDetalle(AnimalDetalle animalDetalle) {
        this.animalDetalle = animalDetalle;
    }

	public List<Vacuna> getVacuna() {
		return vacuna;
	}

	public void setVacuna(List<Vacuna> vacuna) {
		this.vacuna = vacuna;
	}

	public List<Medicamento> getMedicamento() {
		return medicamento;
	}

	public void setMedicamento(List<Medicamento> medicamento) {
		this.medicamento = medicamento;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}	
	
	
    
    
}
