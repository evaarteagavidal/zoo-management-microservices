package cibertec.pe.entity;

import java.time.LocalDate;

public class Recinto {
	
	private int recintoId;
	private String nombre;
	private String tipo;
	private String temperatura;
	private String humedad;
	private String limpiezaFrecuencia;
	private String observaciones;
	private String estado;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer animalId;
	
	public int getRecintoId() {
		return recintoId;
	}

	public void setRecintoId(int recintoId) {
		this.recintoId = recintoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(String temperatura) {
		this.temperatura = temperatura;
	}

	public String getHumedad() {
		return humedad;
	}

	public void setHumedad(String humedad) {
		this.humedad = humedad;
	}

	public String getLimpiezaFrecuencia() {
		return limpiezaFrecuencia;
	}

	public void setLimpiezaFrecuencia(String limpiezaFrecuencia) {
		this.limpiezaFrecuencia = limpiezaFrecuencia;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getAnimalId() {
		return animalId;
	}

	public void setAnimalId(Integer animalId) {
		this.animalId = animalId;
	}
	
	
	
	
	

}
