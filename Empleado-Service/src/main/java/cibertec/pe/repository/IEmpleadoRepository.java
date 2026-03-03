package cibertec.pe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cibertec.pe.model.Empleado;

public interface IEmpleadoRepository extends JpaRepository<Empleado, Integer>{
	
    List<Empleado> findByCargoIgnoreCase(String cargo);

    List<Empleado> findByCargoIgnoreCaseAndEstadoIgnoreCase(String cargo, String estado);
    
    
    //IgnoreCase(para ignorar las mayusculas y minusculas)

}
