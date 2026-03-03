import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { EvolucionService } from './evolucion/evolucion.service';
import * as echarts from 'echarts';
import { AfterViewInit } from '@angular/core';
import { AnimalService } from './animal/animal.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css'],
  imports: [RouterModule, CommonModule]
})

export class DashboardComponent implements AfterViewInit {
  evolucionDatos: any[] = [];
  alertas: any[] = [];
  distribucionEspecie: { especie: string, cantidad: number }[] = [];
  distribucionRecinto: { recinto: string, cantidad: number }[] = [];

  constructor(private evolucionService: EvolucionService, private animalService: AnimalService) {}
/*
  ngOnInit() {
    this.alertaService.getAll().subscribe(data => {
      this.alertas = data;
    });
  }
*/
  ngAfterViewInit() {
    
  }

  getAlertaProxima(): any[] {
    if (!this.alertas) return [];
    const ahora = new Date();
    return this.alertas
      .map(a => {
        const fechaSolo = a.fechaLimite.split('T')[0];
        const fechaHoraLimite = a.horaLimite
          ? new Date(`${fechaSolo}T${a.horaLimite}`)
          : new Date(a.fechaLimite);
        const minutosRestantes = (fechaHoraLimite.getTime() - ahora.getTime()) / (1000 * 60);
        return {
          ...a,
          minutosRestantes: Math.round(minutosRestantes)
        };
      })
      .filter(a => a.minutosRestantes > 0 && a.minutosRestantes <= 180) // Solo próximas (menos de 3 horas y no vencidas)
      .sort((a, b) => a.minutosRestantes - b.minutosRestantes);
  }

  getMinutosRestantes(alerta: any): number {
    const ahora = new Date();
    if (!alerta.fechaLimite) return 0; // Mejor null para saber que no hay fecha
    const fechaSolo = typeof alerta.fechaLimite === 'string'
      ? alerta.fechaLimite.split('T')[0]
      : alerta.fechaLimite;
    const fechaHoraLimite = alerta.horaLimite
      ? new Date(`${fechaSolo}T${alerta.horaLimite}`)
      : new Date(alerta.fechaLimite);
    const minutos = (fechaHoraLimite.getTime() - ahora.getTime()) / (1000 * 60);
    return Math.round(minutos); // Usa Math.round para evitar que 50.9 se muestre como 50
  }

    mostrarGrafico() {
    const chartDom = document.getElementById('main');
    if (chartDom && this.evolucionDatos.length > 0) {
      const fechas = this.evolucionDatos.map(e =>
        new Date(e.fecha).toLocaleDateString('es-ES', { day: '2-digit', month: 'short' })
      );
      const pesos = this.evolucionDatos.map(e => e.pesoPromedio);
      const tallas = this.evolucionDatos.map(e => e.tallaPromedio);

      const myChart = echarts.init(chartDom);
      const option = {
        tooltip: { trigger: 'axis' },
        legend: { data: ['Peso promedio', 'Talla promedio'] },
        xAxis: { type: 'category', data: fechas },
        yAxis: { type: 'value' },
        series: [
          {
            name: 'Peso promedio',
            type: 'line',
            data: pesos,
            smooth: true
          },
          {
            name: 'Talla promedio',
            type: 'line',
            data: tallas,
            smooth: true
          }
        ]
      };
      myChart.setOption(option);
    }
  }

  mostrarGraficoEspecie() {
    const chartDom = document.getElementById('graficoEspecie');
    if (chartDom && this.distribucionEspecie.length > 0) {
      const especies = this.distribucionEspecie.map(e => e.especie);
      const cantidades = this.distribucionEspecie.map(e => e.cantidad);

      const myChart = echarts.init(chartDom);
      myChart.setOption({
        title: { text: 'Número de Animales por Especie', left: 'center', top: 10, textStyle: { fontSize: 16 } },
        grid: { left: 120, right: 40, top: 50, bottom: 30 },
        xAxis: { type: 'value', minInterval: 1 },
        yAxis: { type: 'category', data: especies, inverse: true, axisLabel: { fontSize: 14 } },
        series: [{
          type: 'bar',
          data: cantidades,
          barWidth: 22,
          itemStyle: { color: '#b3c7f7' },
          label: { show: true, position: 'right', fontWeight: 'bold' }
        }]
      });
    }
  }

  mostrarGraficoRecinto() {
    const chartDom = document.getElementById('graficoRecinto');
    if (chartDom && this.distribucionRecinto.length > 0) {
      const recintos = this.distribucionRecinto.map(r => r.recinto);
      const cantidades = this.distribucionRecinto.map(r => r.cantidad);

      const myChart = echarts.init(chartDom);
      myChart.setOption({
        title: { text: 'Número de Animales por Recinto', left: 'center', top: 10, textStyle: { fontSize: 16 } },
        grid: { left: 60, right: 40, top: 50, bottom: 30 },
        xAxis: { type: 'category', data: recintos, axisLabel: { fontSize: 13 } },
        yAxis: { type: 'value', minInterval: 1 },
        series: [{
          type: 'bar',
          data: cantidades,
          barWidth: 32,
          itemStyle: { color: '#e6eaf8' },
          label: { show: true, position: 'top', fontWeight: 'bold' }
        }]
      });
    }
  }
}