// src/app/components/dieta-form/dieta-form.component.ts
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DietaService } from '../dieta/dieta.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  imports: [FormsModule, CommonModule],
  selector: 'app-dieta-form',
  templateUrl: './dieta-form.html'
})

export class DietaFormComponent implements OnInit {
  dieta: any = {
    alimento: '',
    cantidad: '',
    frecuencia: '',
    fechaRegistro: new Date().toISOString().substring(0, 10), 
    animalId: null,
  };
  editMode = false;
  id: number | null = null;

  constructor(
    private dietaService: DietaService,
    private route: ActivatedRoute,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      this.id = Number(params.get('id'));

      if (this.id) {
        this.editMode = true;

        this.dietaService.buscar(this.id).subscribe(data => {
          this.dieta = data;
        });
      }
    });
  }

  guardar() {
    if (this.editMode && this.id) {
      this.dietaService.editar(this.id, this.dieta).subscribe(() => {
        alert('Dieta actualizada');
        this.router.navigate(['/dietas']);
      });
    } else {
      this.dietaService.guardar(this.dieta).subscribe(() => {
        alert('Dieta creada');
        this.router.navigate(['/dietas']);
      });
    }
  }

  cancelar() {
    this.router.navigate(['/dietas']);
  }
}