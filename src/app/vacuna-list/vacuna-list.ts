// src/app/components/vacuna-list/vacuna-list.component.ts
import { Component, OnInit } from '@angular/core';
import { VacunaService } from '../vacuna/vacuna.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule, RouterModule],
  selector: 'app-vacuna-list',
  templateUrl: './vacuna-list.html'
})

export class VacunaListComponent implements OnInit {

  vacunas: any[] = [];

  constructor(private vacunaService: VacunaService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.vacunaService.listar().subscribe({
      next: data => this.vacunas = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar esta vacuna?')) {
      this.vacunaService.eliminar(id).subscribe(() => {
        alert('Vacuna eliminada');
        this.cargar();
      });
    }
  }
}