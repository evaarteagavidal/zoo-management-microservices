// src/app/components/dieta-list/dieta-list.component.ts
import { Component, OnInit } from '@angular/core';
import { DietaService } from '../dieta/dieta.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dieta-list',
  templateUrl: './dieta-list.html',
  imports: [CommonModule, RouterModule],
})
export class DietaListComponent implements OnInit {
  dietas: any[] = [];

  constructor(private dietaService: DietaService) {}

  ngOnInit(): void {
    this.cargarDietas();+
    console.log("ENTRÓ AL ONINIT");
  }

  cargarDietas() {
    this.dietaService.listar().subscribe({
      next: data => this.dietas = data,
      error: err => console.error('Error al cargar dietas:', err)
    });
  }

  eliminarDieta(id: number): void {
    if (confirm('¿Seguro que deseas eliminar esta dieta?')) {
      this.dietaService.eliminar(id).subscribe({
        next: () => {
          alert('Dieta eliminada correctamente');
          this.cargarDietas(); 
        },
        error: err => {
          console.error('Error al eliminar dieta:', err);
          alert('No se pudo eliminar la dieta');
        }
      });
    }
  }
}