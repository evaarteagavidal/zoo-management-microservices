import { Component, OnInit } from '@angular/core';
import { DatePipe } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { FichaMedicaService } from '../fichaMedica/ficha-medica.service';
import { FichaMedicaDetalle } from '../fichaMedica/ficha-medica-detalle';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-ficha-medica-detalle',
  standalone: true,
  templateUrl: './ficha-medica-detalle.component.html', 
  imports: [DatePipe, CommonModule]
})
export class FichaMedicaDetalleComponent implements OnInit {

  detalle!: FichaMedicaDetalle;

  constructor(
    private route: ActivatedRoute,
    private fichaService: FichaMedicaService
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];

    this.fichaService.obtenerDetalle(id).subscribe(data => {
      this.detalle = data;
    });
  }
}