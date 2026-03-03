import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { AnimalService } from '../animal/animal.service';
import { CommonModule } from '@angular/common';
import { AnimalDetalle } from '../animal/AnimalDetalle';

@Component({
  selector: 'app-animal-ficha',
  templateUrl: './animal-ficha.html',
  imports: [CommonModule],
})
export class AnimalFichaComponent implements OnInit {

  detalle!: AnimalDetalle;

  constructor(
    private route: ActivatedRoute,
    private animalService: AnimalService
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];

    this.animalService.obtenerDetalle(id).subscribe(data => {
      this.detalle = data;
    });
  }
}
