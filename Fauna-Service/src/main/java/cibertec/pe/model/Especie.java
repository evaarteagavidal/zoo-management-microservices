package cibertec.pe.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_especie")
public class Especie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int especieId;
	public String nombreComun;
	public String nombreCientifico;
	public String categoria;
	public String estadoConservacion;
	public String observaciones;
	
	public Especie() {
	}

	public Especie(String nombreComun, String nombreCientifico, String categoria, String estadoConservacion,
			String observaciones) {
		this.nombreComun = nombreComun;
		this.nombreCientifico = nombreCientifico;
		this.categoria = categoria;
		this.estadoConservacion = estadoConservacion;
		this.observaciones = observaciones;
	}

	public int getEspecieId() {
		return especieId;
	}

	public void setEspecieId(int especieId) {
		this.especieId = especieId;
	}

	public String getNombreComun() {
		return nombreComun;
	}

	public void setNombreComun(String nombreComun) {
		this.nombreComun = nombreComun;
	}

	public String getNombreCientifico() {
		return nombreCientifico;
	}

	public void setNombreCientifico(String nombreCientifico) {
		this.nombreCientifico = nombreCientifico;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getEstadoConservacion() {
		return estadoConservacion;
	}

	public void setEstadoConservacion(String estadoConservacion) {
		this.estadoConservacion = estadoConservacion;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
	

}
