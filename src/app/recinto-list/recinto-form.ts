import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { RecintoService } from '../recinto/recinto.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-recinto-form',
  templateUrl: './recinto-form.html',
  imports: [FormsModule, CommonModule]
})
export class RecintoFormComponent implements OnInit {

  recinto: any = {
    nombre: '',
    tipo: '',
    temperatura: null,
    humedad: null,
    limpiezaFrecuencia: '',
    observaciones: '',
    estado: 'Activo',
    fechaRegistro: new Date().toISOString().substring(0, 10),
    animalId: null
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private recintoService: RecintoService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

 ngOnInit(): void {
  this.route.paramMap.subscribe(params => {
    const paramId = params.get('id');

    if (paramId) {
      this.id = Number(paramId);

      if (!isNaN(this.id)) {
        this.editMode = true;

        this.recintoService.buscar(this.id).subscribe({
          next: data => {
            this.recinto = { ...this.recinto, ...data };
          },
          error: err => console.error('Error cargando recinto:', err)
        });
      }
    }
  });
}

  guardar() {
    if (this.editMode && this.id) {
      this.recintoService.editar(this.id, this.recinto).subscribe(() => {
        alert('Recinto actualizado');
        this.router.navigate(['/recintos']);
      });
    } else {
      this.recintoService.guardar(this.recinto).subscribe(() => {
        alert('Recinto creado');
        this.router.navigate(['/recintos']);
      });
    }
  }

  cancelar() {
    this.router.navigate(['/recintos']);
  }
}