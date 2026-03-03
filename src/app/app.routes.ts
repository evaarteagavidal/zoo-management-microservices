import { NgModule } from '@angular/core';
import { RouterModule, Routes, ExtraOptions } from '@angular/router';
import { EspecieListComponent } from './especie-list/especie-list';
import { EspecieFormComponent } from './especie-list/especie-form';
import { RecintoListComponent } from './recinto-list/recinto-list';
import { RecintoFormComponent } from './recinto-list/recinto-form';
import { AnimalListComponent } from './animal-list/animal-list';
import { AnimalFormComponent } from './animal-list/animal-form';
import { EmpleadoListComponent } from './empleado-list/empleado-list';
import { EmpleadoFormComponent } from './empleado-list/empleado-form';
import { FichaMedicaFormComponent } from './fichaMedica-list/fichaMedica-form';
import { FichaMedicaListComponent } from './fichaMedica-list/fichaMedica-list';
import { FichaMedicaDetalleComponent } from './fichaMedica-list/ficha-medica-detalle.component';
import { VacunaListComponent } from './vacuna-list/vacuna-list';
import { VacunaFormComponent } from './vacuna-list/vacuna-form';
import { MedicamentoListComponent } from './medicamento-list/medicamento-list';
import { MedicamentoFormComponent } from './medicamento-list/medicamento-form';
import { EvolucionListComponent } from './evolucion-list/evolucion-list';
import { EvolucionFormComponent } from './evolucion-list/evolucion-form';
import { DietaListComponent } from './dieta-list/dieta-list';
import { DietaFormComponent } from './dieta-list/dieta-form';
import { DashboardComponent } from './dashboard';
import { AnimalFichaComponent } from './animal-list/animal-ficha';

export const routes: Routes = [
  { path: 'especies', component: EspecieListComponent },
  { path: 'especies/nueva', component: EspecieFormComponent },
  { path: 'especies/editar/:id', component: EspecieFormComponent },
  { path: 'animales', component: AnimalListComponent },
  { path: 'animales/nuevo', component: AnimalFormComponent },
  { path: 'animales/editar/:id', component: AnimalFormComponent },
  { path: 'recintos', component: RecintoListComponent },
  { path: 'recintos/nuevo', component: RecintoFormComponent },
  { path: 'recintos/editar/:id', component: RecintoFormComponent },
  { path: 'empleado', component: EmpleadoListComponent },
  { path: 'empleado/nuevo', component: EmpleadoFormComponent },
  { path: 'empleado/editar/:id', component: EmpleadoFormComponent },
  { path: 'fichaMedica', component: FichaMedicaListComponent },
  { path: 'fichas-medicas/nueva', component: FichaMedicaFormComponent},
  { path: 'fichas-medicas/editar/:id', component: FichaMedicaFormComponent},
  {path: 'fichas-medicas/detalle/:id', component: FichaMedicaDetalleComponent},
  { path: 'vacunas', component: VacunaListComponent },
  { path: 'vacunas/nuevo', component: VacunaFormComponent },
  { path: 'vacunas/editar/:id', component: VacunaFormComponent },
  { path: 'medicamentos', component: MedicamentoListComponent },
  { path: 'medicamentos/nuevo', component: MedicamentoFormComponent },
  { path: 'medicamentos/editar/:id', component: MedicamentoFormComponent },
  { path: 'evoluciones', component: EvolucionListComponent },
  { path: 'evoluciones/nueva', component: EvolucionFormComponent },
  { path: 'evoluciones/editar/:id', component: EvolucionFormComponent },
  { path: 'dietas', component: DietaListComponent },
  { path: 'dietas/nueva', component: DietaFormComponent },
  { path: 'dietas/editar/:id', component: DietaFormComponent },
  { path: 'animales/ficha/:id', component: AnimalFichaComponent },  
  { path: 'dashboard', component: DashboardComponent },
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
];

const routerOptions: ExtraOptions = {
  onSameUrlNavigation: 'reload'
};

@NgModule({  
  imports: [ RouterModule.forRoot(routes, routerOptions) ],
  exports: [RouterModule]
})
export class AppRoutingModule { }


