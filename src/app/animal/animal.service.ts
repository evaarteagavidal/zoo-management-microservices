import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AnimalDetalle } from './AnimalDetalle';

@Injectable({
  providedIn: 'root'
})
export class AnimalService {

  private baseUrl = 'http://localhost:8082/api/fauna/animal';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/listAllAnimals`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/findAnimal/${id}`);
  }

  crear(animal: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/createAnimal`, animal);
  }

  editar(id: number, animal: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/editAnimal/${id}`, animal,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/deleteAnimal/${id}`,
      { responseType: 'text' as 'json' }
    );
  }

  obtenerDetalle(id: number) {
    return this.http.get<AnimalDetalle>(`${this.baseUrl}/detalle/${id}`);
  }
}