// src/app/components/medicamento-form/medicamento-form.component.ts
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { MedicamentoService } from '../medicamento/medicamento.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-medicamento-form',
  templateUrl: './medicamento-form.html',
  imports: [FormsModule, CommonModule],
})
export class MedicamentoFormComponent implements OnInit {

  medicamento: any = {
    nombre: '',
    dosis: '',
    viaAdministracion: '',
    fechaAdministracion: '',
    observaciones: '',
    fechaRegistro: new Date().toISOString().substring(0, 10),
    fichaMedicaId: null
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private medicamentoService: MedicamentoService,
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

          this.medicamentoService.buscar(this.id).subscribe({
            next: data => {
              this.medicamento = { ...this.medicamento, ...data };
            },
            error: err => console.error('Error cargando medicamento:', err)
          });
        }
      }
    });
  }

  guardar() {
    if (this.editMode && this.id) {
      this.medicamentoService.editar(this.id, this.medicamento).subscribe(() => {
        alert('Medicamento actualizado');
        this.router.navigate(['/medicamentos']);
      });
    } else {
      this.medicamentoService.guardar(this.medicamento).subscribe(() => {
        alert('Medicamento creado');
        this.router.navigate(['/medicamentos']);
      });
    }
  }

  cancelar() {
    this.router.navigate(['/medicamentos']);
  }
}