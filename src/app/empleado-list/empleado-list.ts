import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { EmpleadoService } from '../empleado/empleado.service';

@Component({
  selector: 'app-empleado-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './empleado-list.html'
})

export class EmpleadoListComponent implements OnInit {

  empleados: any[] = [];

  constructor(private empleadoService: EmpleadoService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.empleadoService.listar().subscribe({
      next: data => this.empleados = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar este empleado?')) {
      this.empleadoService.eliminar(id).subscribe(() => {
        alert('Empleado eliminado');
        this.cargar();
      });
    }
  }
}
