import { Component, OnInit } from '@angular/core';
import { RecintoService } from '../recinto/recinto.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-recinto-list',
  imports: [CommonModule, RouterModule],
  templateUrl: './recinto-list.html',
})
export class RecintoListComponent implements OnInit {

  recintos: any[] = [];

  constructor(private recintoService: RecintoService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.recintoService.listar().subscribe({
      next: data => this.recintos = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar este recinto?')) {
      this.recintoService.eliminar(id).subscribe(() => {
        alert('Recinto eliminado');
        this.cargar();
      });
    }
  }
}