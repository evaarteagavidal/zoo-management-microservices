// src/app/components/ficha-medica-form/ficha-medica-form.component.ts
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { FichaMedicaService } from '../fichaMedica/ficha-medica.service';


@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-ficha-medica-form',
  templateUrl: './fichaMedica-form.html'
})
export class FichaMedicaFormComponent implements OnInit {

  ficha: any = {
    fechaRegistro: new Date().toISOString().substring(0, 10),
    diagnostico: '',
    tratamiento: '',
    observaciones: '',
    animalId: null,
    empleadoId: null
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private fichaService: FichaMedicaService,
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

          this.fichaService.buscar(this.id).subscribe({
            next: data => {
              this.ficha = { ...this.ficha, ...data };
            },
            error: err => console.error('Error cargando ficha médica:', err)
          });

        }
      }

    });

  }

  guardar() {

    if (this.editMode && this.id) {

      this.fichaService.editar(this.id, this.ficha).subscribe(() => {
        alert('Ficha médica actualizada');
        this.router.navigate(['/fichaMedica']);
      });

    } else {

      this.fichaService.guardar(this.ficha).subscribe(() => {
        alert('Ficha médica creada');
        this.router.navigate(['/fichaMedica']);
      });

    }

  }

  cancelar() {
    this.router.navigate(['/fichaMedica']);
  }

}