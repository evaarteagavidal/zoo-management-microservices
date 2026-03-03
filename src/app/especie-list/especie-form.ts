import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EspecieService } from '../especie/especie.service';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-especie-form',
  imports: [CommonModule, FormsModule],
  templateUrl: './especie-form.html'
})
export class EspecieFormComponent implements OnInit {

  especie: any = {
    nombreComun: '',
    nombreCientifico: '',
    categoria: '',
    estadoConservacion: '',
    observaciones: ''
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private especieService: EspecieService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const paramId = params.get('id');

      if(paramId){
        this.id = Number(paramId);
        this.editMode = true;

        this.especieService.buscar(this.id).subscribe(data => {
          this.especie = data;
        });
      }
    });
  }

  guardar() {
    if(this.editMode && this.id){
      this.especieService.editar(this.id, this.especie).subscribe(() => {
        alert('Especie actualizada');
        this.router.navigate(['/especies']);
      });
    } else {
      this.especieService.crear(this.especie).subscribe(() => {
        alert('Especie registrada');
        this.router.navigate(['/especies']);
      });
    }
  }

  cancelar(){
    this.router.navigate(['/especies']);
  }
}