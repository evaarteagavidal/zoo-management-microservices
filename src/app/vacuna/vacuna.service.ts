// src/app/services/vacuna.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})

export class VacunaService {

  private apiUrl = 'http://localhost:8082/api/vacuna';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/listAllVacunas`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/findVacuna/${id}`);
  }

  guardar(vacuna: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/createVacuna`, vacuna);
  }

  editar(id: number, vacuna: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/editVacuna/${id}`, vacuna, 
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteVacuna/${id}`, 
      { responseType: 'text' as 'json' }
    );
  }

  listarPorFicha(fichaMedicaId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/listByFichaMedica/${fichaMedicaId}`);
  }
}