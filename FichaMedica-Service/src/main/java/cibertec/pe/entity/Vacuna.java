package cibertec.pe.entity;

import java.time.LocalDate;

public class Vacuna {

	private Integer vacunaId;
	private String nombre;
	private String lote;
	private LocalDate fechaAplicacion;
	private LocalDate proximaAplicacion;
	private String observaciones;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer fichaMedicaId;
	
	public Integer getVacunaId() {
		return vacunaId;
	}

	public void setVacunaId(Integer vacunaId) {
		this.vacunaId = vacunaId;
	}

	public void setFichaMedicaId(Integer fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getLote() {
		return lote;
	}

	public void setLote(String lote) {
		this.lote = lote;
	}

	public LocalDate getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(LocalDate fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public LocalDate getProximaAplicacion() {
		return proximaAplicacion;
	}

	public void setProximaAplicacion(LocalDate proximaAplicacion) {
		this.proximaAplicacion = proximaAplicacion;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public int getFichaMedicaId() {
		return fichaMedicaId;
	}

	public void setFichaMedicaId(int fichaMedicaId) {
		this.fichaMedicaId = fichaMedicaId;
	}
	
	
	
	
	
}
