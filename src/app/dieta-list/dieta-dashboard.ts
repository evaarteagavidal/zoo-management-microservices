/*import { Component, OnInit, AfterViewInit } from '@angular/core';
import * as echarts from 'echarts';
import { DietaService } from '../dieta/dieta.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dieta-dashboard',
  templateUrl: './dieta-dashboard.html',
  styleUrls: ['./dieta-dashboard.css'],
  standalone: true,
  imports: [CommonModule]
})
export class DietaDashboardComponent implements OnInit, AfterViewInit {
  alimentacionPorEspecie: any[] = [];
  totalAlimentacion = 0;
  variacion = 0;
  detalles: any[] = [];

  constructor(private dietaService: DietaService) {}

  ngOnInit() {
    this.cargarDatos();
  }

  ngAfterViewInit() {
    this.initAlimentacionPorEspecieChart();
    this.initTotalAlimentacionChart();
  }

  cargarDatos() {
    this.dietaService.getAlimentacionPorEspecie().subscribe(data => {
      this.alimentacionPorEspecie = data;
      this.initAlimentacionPorEspecieChart();
    });

    this.dietaService.getTotalAlimentacion().subscribe(data => {
      this.totalAlimentacion = data.total;
      this.variacion = data.variacion;
      this.initTotalAlimentacionChart();
    });

    this.dietaService.getDetallesAlimentacion().subscribe(data => {
      this.detalles = data;
    });
  }

  initAlimentacionPorEspecieChart() {
    const chartDom = document.getElementById('alimentacionEspecie');
    if (chartDom && this.alimentacionPorEspecie.length > 0) {
      const myChart = echarts.init(chartDom);
      myChart.setOption({
        title: { text: 'Alimentación por Especie', left: 'center' },
        tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
        xAxis: { type: 'value', name: 'Kg' },
        yAxis: {
          type: 'category',
          data: this.alimentacionPorEspecie.map(e => e.especie)
        },
        series: [{
          type: 'bar',
          data: this.alimentacionPorEspecie.map(e => e.cantidad),
          itemStyle: { color: '#4e79a7' },
          barWidth: '50%',
          label: { show: true, position: 'right' }
        }]
      });
    }
  }

  initTotalAlimentacionChart() {
    const chartDom2 = document.getElementById('totalAlimentacion');
    if (chartDom2) {
      const myChart2 = echarts.init(chartDom2);
      myChart2.setOption({
        series: [
          {
            type: 'gauge',
            radius: '90%',
            startAngle: 180,
            endAngle: 0,
            min: 0,
            max: 1500,
            splitNumber: 6,
            progress: {
              show: true,
              width: 12,
              itemStyle: {
                color: '#4caf50'
              }
            },
            axisLine: {
              lineStyle: {
                width: 12,
                color: [[1, '#e0e7ef']]
              }
            },
            axisTick: {
              show: true,
              splitNumber: 5,
              lineStyle: {
                color: '#bbb',
                width: 1
              },
              length: 8
            },
            splitLine: {
              show: true,
              length: 16,
              lineStyle: {
                color: '#bbb',
                width: 2
              }
            },
            axisLabel: {
              show: true,
              distance: 16,
              color: '#888',
              fontSize: 10,
              formatter: '{value}'
            },
            pointer: {
              show: true,
              length: '55%',
              width: 5,
              itemStyle: { color: '#4caf50' }
            },
            anchor: {
              show: true,
              showAbove: true,
              size: 14,
              itemStyle: { borderWidth: 4, color: '#4caf50' }
            },
            title: { show: false },
            detail: {
              valueAnimation: true,
              fontSize: 32,
              fontWeight: 'bold',
              offsetCenter: [0, '60%'],
              color: '#222',
              formatter: (value: number) => `${value} kg`
            },
            data: [{ value: this.totalAlimentacion }]
          }
        ]
      });
    }
  }
}*/