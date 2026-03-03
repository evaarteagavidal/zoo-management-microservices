import { Component, OnInit } from '@angular/core';
import { MedicamentoService } from '../medicamento/medicamento.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule, RouterModule],
  selector: 'app-medicamento-list',
  templateUrl: './medicamento-list.html',
  styleUrls: ['./medicamento-list.css'],
})
export class MedicamentoListComponent implements OnInit {

  medicamentos: any[] = [];

  constructor(private medicamentoService: MedicamentoService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.medicamentoService.listar().subscribe({
      next: data => this.medicamentos = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if (confirm('¿Seguro de eliminar este medicamento?')) {
      this.medicamentoService.eliminar(id).subscribe(() => {
        alert('Medicamento eliminado');
        this.cargar();
      });
    }
  }
}