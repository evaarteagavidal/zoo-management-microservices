import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FichaMedicaDetalle } from './ficha-medica-detalle';

@Injectable({
  providedIn: 'root'
})

export class FichaMedicaService {

  private baseUrl = 'http://localhost:8082/api/fichaMedica';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listAllFichaMedica`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/findFichaMedica/${id}`);
  }

  guardar(ficha: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/createFichaMedica`, ficha);
  }

  editar(id: number, ficha: any): Observable<any> {
    return this.http.put<any>(`${this.baseUrl}/editFichaMedica/${id}`, ficha,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete<any>(`${this.baseUrl}/deleteFichaMedica/${id}`,
      { responseType: 'text' as 'json' }
    );
  }

  obtenerDetalle(id: number) {
  return this.http.get<FichaMedicaDetalle>(
    `${this.baseUrl}/detalleFichaMedica/${id}`
  );
}

}