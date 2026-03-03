package cibertec.pe.model;

import java.util.List;

import cibertec.pe.entity.Dieta;
import cibertec.pe.entity.Recinto;

public class AnimalDetalle {

    private Animal animal;
    private Especie especie;
    private Evolucion evolucion;
    private List<Dieta> dieta;
    private List<Recinto> recinto;
    
	public Animal getAnimal() {
		return animal;
	}
	public void setAnimal(Animal animal) {
		this.animal = animal;
	}
	public Especie getEspecie() {
		return especie;
	}
	public void setEspecie(Especie especie) {
		this.especie = especie;
	}
	public Evolucion getEvolucion() {
		return evolucion;
	}
	public void setEvolucion(Evolucion evolucion) {
		this.evolucion = evolucion;
	}
	public List<Dieta> getDieta() {
		return dieta;
	}
	public void setDieta(List<Dieta> dieta) {
		this.dieta = dieta;
	}
	public List<Recinto> getRecinto() {
		return recinto;
	}
	public void setRecinto(List<Recinto> recinto) {
		this.recinto = recinto;
	}
	
	

    
    
}