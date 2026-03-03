import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RecintoService {
  private baseUrl = 'http://localhost:8082/api/recinto';

  constructor(private http: HttpClient) {}

  listar() {
    return this.http.get<any[]>(`${this.baseUrl}/listAllRecintos`);
  }

  buscar(id: number) {
    return this.http.get<any>(`${this.baseUrl}/findRecinto/${id}`);
  }

  guardar(recinto: any) {
    return this.http.post(`${this.baseUrl}/createRecinto`, recinto, {
      responseType: 'text' as 'json'
    });
  }

  editar(id: number, recinto: any) {
    return this.http.put(`${this.baseUrl}/editRecinto/${id}`, recinto, {
      responseType: 'text' as 'json'
    });
  }

  eliminar(id: number) {
    return this.http.delete(`${this.baseUrl}/deleteRecinto/${id}`, {
      responseType: 'text' as 'json'
    });
  }

  listarPorAnimal(animalId: number) {
    return this.http.get<any[]>(`${this.baseUrl}/listByAnimal/${animalId}`);
  }
}