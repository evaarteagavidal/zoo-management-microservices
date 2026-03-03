import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})

export class EvolucionService {

  private baseUrl = 'http://localhost:8082/api/fauna/evolucion';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listAllEvoluciones`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/findEvolucion/${id}`);
  }

  crear(evolucion: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/createEvolucion`, evolucion);
  }

  editar(id: number, evolucion: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/editEvolucion/${id}`, evolucion,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/deleteEvolucion/${id}`,
      { responseType: 'text' as 'json' }
    );
  }

  listarPorAnimal(idAnimal: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listEvolucionesByAnimal/${idAnimal}`);
  }
}