import { Component, signal } from '@angular/core';
import { RouterOutlet, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterModule, CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('ZooManager.Client');

    items = [
    { nombre: 'Recintos', ruta: '/recintos' },
    { nombre: 'Animales', ruta: '/animales' },
    { nombre: 'Empleado', ruta: '/empleado' },
    { nombre: 'Fichas Médicas', ruta: '/fichaMedica' },
    { nombre: 'Vacunas', ruta: '/vacunas' },
    { nombre: 'Medicamentos', ruta: '/medicamentos' },
    { nombre: 'Evoluciones', ruta: '/evoluciones' },
    { nombre: 'Dietas', ruta: '/dietas' },
    { nombre: 'Especies', ruta: '/especies' }
  ];
}
