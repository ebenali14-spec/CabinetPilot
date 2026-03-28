import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { AppointmentDTO, AppointmentGenerateDTO } from '../../../../models/appointment-generate-dto';
import { Observable } from 'rxjs';
import { ResDTO } from '../../../../models/response-dto';
const URL="http://localhost:8090/rdv"
@Injectable({
  providedIn: 'root',
})
export class AppointmentService {
  private readonly http:HttpClient=inject(HttpClient)
  addAppointment(app:AppointmentGenerateDTO):Observable<ResDTO>{
    return this.http.post<ResDTO>(URL+"/add",app) 
   }
   getAllAppointmentsByPatientId( id:number):Observable<AppointmentDTO[]>{
    return this.http.get<AppointmentDTO[]>(URL+"/patient/"+id);
   }
   getAllApointments():Observable<AppointmentDTO[]>{
    return this.http.get<AppointmentDTO[]>(URL+"/all");
   }

  
}
