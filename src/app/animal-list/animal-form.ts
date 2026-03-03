import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AnimalService } from '../animal/animal.service';

@Component({
  selector: 'app-animal-form',
  templateUrl: './animal-form.html',
  standalone: true,
  imports: [CommonModule, FormsModule]
})

export class AnimalFormComponent implements OnInit {

  animal: any = {
    nombre: '',
    sexo: '',
    fechaNacimiento: '',
    fechaRegistro: new Date().toISOString().substring(0,10),
    especieId: 0
  };

  id: number | null = null;
  editMode = false;

  constructor(
    private animalService: AnimalService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {

    const idParam = this.route.snapshot.paramMap.get('id');

    if (idParam !== null) {

      const idNumber = Number(idParam);

      if (!isNaN(idNumber)) {

        this.id = idNumber;
        this.editMode = true;

        this.animalService.buscar(this.id).subscribe({
          next: data => this.animal = data,
          error: err => console.error(err)
        });

      }

    }

  }

  guardar() {
    if(this.editMode && this.id){
      this.animalService.editar(this.id, this.animal).subscribe(() => {
        alert('Animal actualizado');
        this.router.navigate(['/animales']);
      });
    } else {
      this.animalService.crear(this.animal).subscribe(() => {
        alert('Animal registrado');
        this.router.navigate(['/animales']);
      });
    }
  }

  cancelar(){
    this.router.navigate(['/animales']);
  }
}