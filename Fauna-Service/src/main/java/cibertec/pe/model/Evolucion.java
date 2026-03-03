package cibertec.pe.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_evolucion")
public class Evolucion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int evolucionId;
	private LocalDate fechaEvolucion;
	private double peso;
	private double talla;
	private String alimentacion;
	private String comportamiento;
	private LocalDate fechaRegistro = LocalDate.now();
	
	private int animalId;
	
	public Evolucion() {
	}

	public Evolucion(LocalDate fechaEvolucion, double peso, double talla, String alimentacion, String comportamiento,
			LocalDate fechaRegistro, int animalId) {
		this.fechaEvolucion = fechaEvolucion;
		this.peso = peso;
		this.talla = talla;
		this.alimentacion = alimentacion;
		this.comportamiento = comportamiento;
		this.fechaRegistro = LocalDate.now();
		this.animalId = animalId;
	}

	public int getEvolucionId() {
		return evolucionId;
	}

	public void setEvolucionId(int evolucionId) {
		this.evolucionId = evolucionId;
	}

	public LocalDate getFechaEvolucion() {
		return fechaEvolucion;
	}

	public void setFechaEvolucion(LocalDate fechaEvolucion) {
		this.fechaEvolucion = fechaEvolucion;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public double getTalla() {
		return talla;
	}

	public void setTalla(double talla) {
		this.talla = talla;
	}

	public String getAlimentacion() {
		return alimentacion;
	}

	public void setAlimentacion(String alimentacion) {
		this.alimentacion = alimentacion;
	}

	public String getComportamiento() {
		return comportamiento;
	}

	public void setComportamiento(String comportamiento) {
		this.comportamiento = comportamiento;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public int getAnimalId() {
		return animalId;
	}

	public void setAnimalId(int animalId) {
		this.animalId = animalId;
	}
	
	

}
