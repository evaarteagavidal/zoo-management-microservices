import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})

export class EmpleadoService {

  private apiUrl = 'http://localhost:8082/api/empleado';

  constructor(private http: HttpClient) {}

  listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/listarEmpleados`);
  }

  buscar(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/findEmpleado/${id}`);
  }

  guardar(empleado: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/createEmpleado`, empleado);
  }

  editar(id: number, empleado: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/editEmpleado/${id}`, empleado,
      { responseType: 'text' as 'json' }
    );
  }

  eliminar(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteEmpleado/${id}`,
      { responseType: 'text' as 'json' }
    );
  }
}