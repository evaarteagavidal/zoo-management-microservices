import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { EspecieService } from '../especie/especie.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-especie-list',
  imports: [CommonModule, RouterModule],
  templateUrl: './especie-list.html',
  styleUrl: './especie-list.css'
})
export class EspecieListComponent implements OnInit {

  especies: any[] = [];

  constructor(private especieService: EspecieService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.especieService.listar().subscribe({
      next: data => this.especies = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar esta especie?')) {
      this.especieService.eliminar(id).subscribe(() => {
        alert('Especie eliminada');
        this.cargar();
      });
    }
  }
}