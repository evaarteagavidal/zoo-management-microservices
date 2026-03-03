import { Component, OnInit } from '@angular/core';
import { EvolucionService } from '../evolucion/evolucion.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule, RouterModule],
  selector: 'app-evolucion-list',
  templateUrl: './evolucion-list.html',
  styleUrls: ['./evolucion-list.css'],
})
export class EvolucionListComponent implements OnInit {

  evoluciones: any[] = [];

  constructor(private evolucionService: EvolucionService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.evolucionService.listar().subscribe({
      next: data => this.evoluciones = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar esta evolución?')) {
      this.evolucionService.eliminar(id).subscribe(() => {
        alert('Evolución eliminada');
        this.cargar();
      });
    }
  }
}