package cibertec.pe.entity;

import java.time.LocalDate;

public class Dieta {
	
	private int dietaId;
	private String alimento;
	private String cantidad;
	private String frecuencia;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private Integer animalId;

	public int getDietaId() {
		return dietaId;
	}

	public void setDietaId(int dietaId) {
		this.dietaId = dietaId;
	}

	public String getAlimento() {
		return alimento;
	}

	public void setAlimento(String alimento) {
		this.alimento = alimento;
	}

	public String getCantidad() {
		return cantidad;
	}

	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}

	public String getFrecuencia() {
		return frecuencia;
	}

	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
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
