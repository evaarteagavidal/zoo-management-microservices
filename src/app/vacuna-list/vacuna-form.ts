// src/app/components/vacuna-form/vacuna-form.component.ts
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { VacunaService } from '../vacuna/vacuna.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-vacuna-form',
  templateUrl: './vacuna-form.html',
  imports: [FormsModule, CommonModule],
})

export class VacunaFormComponent implements OnInit {

  vacuna: any = {
    nombre: '',
    lote: '',
    fechaAplicacion: '',
    proximaAplicacion: '',
    observaciones: '',
    fechaRegistro: new Date().toISOString().substring(0,10),
    fichaMedicaId: null
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private vacunaService: VacunaService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const paramId = params.get('id');

      if(paramId){
        this.id = Number(paramId);
        this.editMode = true;

        this.vacunaService.buscar(this.id).subscribe(data => {
          this.vacuna = data;
        });
      }
    });
  }

  guardar() {
    if(this.editMode && this.id){
      this.vacunaService.editar(this.id, this.vacuna).subscribe(() => {
        alert('Vacuna actualizada');
        this.router.navigate(['/vacunas']);
      });
    } else {
      this.vacunaService.guardar(this.vacuna).subscribe(() => {
        alert('Vacuna creada');
        this.router.navigate(['/vacunas']);
      });
    }
  }

  cancelar(){
    this.router.navigate(['/vacunas']);
  }
}