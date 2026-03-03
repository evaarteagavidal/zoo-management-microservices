import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MedicamentoService {

  private baseUrl = 'http://localhost:8082/api/medicamento';

  constructor(private http: HttpClient) {}

  listar() {
    return this.http.get<any[]>(`${this.baseUrl}/listAllMedicamentos`);
  }

  buscar(id: number) {
    return this.http.get<any>(`${this.baseUrl}/findMedicamento/${id}`);
  }

  guardar(data: any) {
    return this.http.post(`${this.baseUrl}/createMedicamento`, data);
  }

  editar(id: number, data: any) {
    return this.http.put(
      `${this.baseUrl}/editMedicamento/${id}`, data,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number) {
    return this.http.delete(
      `${this.baseUrl}/deleteMedicamento/${id}`,
      { responseType: 'text' as 'json' }
    );
  }

  listarPorFicha(fichaId: number) {
    return this.http.get<any[]>(`${this.baseUrl}/listByFichaMedica/${fichaId}`);
  }
}