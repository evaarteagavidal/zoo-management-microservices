import { Component, OnInit } from '@angular/core';
import { FichaMedicaService } from '../../app/fichaMedica/ficha-medica.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-ficha-medica-list',
  imports: [CommonModule, RouterModule],
  templateUrl: './fichaMedica-list.html',
  styleUrl: './fichaMedica-list.css'
})

export class FichaMedicaListComponent implements OnInit {

  fichas: any[] = [];

  constructor(private fichaService: FichaMedicaService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.fichaService.listar().subscribe({
      next: data => this.fichas = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if (confirm('¿Seguro de eliminar esta ficha médica?')) {
      this.fichaService.eliminar(id).subscribe(() => {
        alert('Ficha médica eliminada');
        this.cargar();
      });
    }
  }

}