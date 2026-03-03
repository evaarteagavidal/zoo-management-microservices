import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { EmpleadoService} from '../empleado/empleado.service';


@Component({
  selector: 'app-empleado-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './empleado-form.html'
})

export class EmpleadoFormComponent implements OnInit {

  empleado: any = {
    nombre: '',
    apellido: '',
    cargo: '',
    especialidad: '',
    telefono: '',
    email: '',
    estado: 'Activo',
    fechaRegistro: new Date().toISOString().substring(0,10)
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private empleadoService: EmpleadoService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const paramId = params.get('id');

      if(paramId){
        this.id = Number(paramId);
        this.editMode = true;

        this.empleadoService.buscar(this.id).subscribe(data => {
          this.empleado = data;
        });
      }
    });
  }

  guardar() {
    if(this.editMode && this.id){
      this.empleadoService.editar(this.id, this.empleado).subscribe(() => {
        alert('Empleado actualizado');
        this.router.navigate(['/empleado']);
      });
    } else {
      this.empleadoService.guardar(this.empleado).subscribe(() => {
        alert('Empleado registrado');
        this.router.navigate(['/empleado']);
      });
    }
  }

  cancelar(){
    this.router.navigate(['/empleado']);
  }
}