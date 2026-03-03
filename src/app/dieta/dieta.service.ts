// src/app/services/dieta.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DietaService {

  private baseUrl = 'http://localhost:8082/api/dieta';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listAllDietas`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/findDieta/${id}`);
  }

  guardar(dieta: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/createDieta`, dieta);
  }

  editar(id: number, dieta: any): Observable<any> {
    return this.http.put<any>(`${this.baseUrl}/editDieta/${id}`, dieta,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
  return this.http.delete(`${this.baseUrl}/deleteDieta/${id}`,
     { responseType: 'text' as 'json' }
  );
}
}