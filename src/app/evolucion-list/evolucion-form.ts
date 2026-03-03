// src/app/components/evolucion-form/evolucion-form.component.ts
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { EvolucionService } from '../evolucion/evolucion.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-evolucion-form',
  templateUrl: './evolucion-form.html',
  imports: [FormsModule, CommonModule],
})

export class EvolucionFormComponent implements OnInit {

  evolucion: any = {
    fechaEvolucion: '',
    peso: 0,
    talla: 0,
    alimentacion: '',
    comportamiento: '',
    fechaRegistro: new Date().toISOString().substring(0,10),
    animalId: 0
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private evolucionService: EvolucionService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const paramId = params.get('id');

      if(paramId){
        this.id = Number(paramId);
        this.editMode = true;

        this.evolucionService.buscar(this.id).subscribe(data => {
          this.evolucion = data;
        });
      }
    });
  }

  guardar() {
    if(this.editMode && this.id){
      this.evolucionService.editar(this.id, this.evolucion).subscribe(() => {
        alert('Evolución actualizada');
        this.router.navigate(['/evoluciones']);
      });
    } else {
      this.evolucionService.crear(this.evolucion).subscribe(() => {
        alert('Evolución registrada');
        this.router.navigate(['/evoluciones']);
      });
    }
  }

  cancelar(){
    this.router.navigate(['/evoluciones']);
  }
}