import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { AnimalService } from '../animal/animal.service';

@Component({
  selector: 'app-animal-list',
  templateUrl: './animal-list.html',
  standalone: true,
  imports: [CommonModule, RouterModule]
})
export class AnimalListComponent implements OnInit {

  animales: any[] = [];

  constructor(private animalService: AnimalService) {}

  ngOnInit(): void {
    this.cargar();
  }

  cargar() {
    this.animalService.listar().subscribe({
      next: data => this.animales = data,
      error: err => console.error(err)
    });
  }

  eliminar(id: number) {
    if(confirm('¿Seguro de eliminar este animal?')) {
      this.animalService.eliminar(id).subscribe(() => {
        alert('Animal eliminado');
        this.cargar();
      });
    }
  }
}