import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})

export class EspecieService {

  private baseUrl = 'http://localhost:8082/api/fauna/especie';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listAllEspecies`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/findEspecies/${id}`);
  }

  crear(especie: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/createEspecies`, especie);
  }

  editar(id: number, especie: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/editEspecies/${id}`, especie,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/deleteEspecies/${id}`,
      { responseType: 'text' as 'json' }
    );
  }
}