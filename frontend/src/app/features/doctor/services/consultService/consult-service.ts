import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Consultation, CreateConsultation } from '../../../../models/doctor';
import { HttpClient } from '@angular/common/http';
import { ResDTO } from '../../../../models/response-dto';
import { ConsultationDTO } from '../../../../models/creneau-dto';
const URL="http://localhost:8090/consultation"
@Injectable({
  providedIn: 'root',
})
export class ConsultService {
  private readonly http:HttpClient=inject(HttpClient)
 createConsultation(payload:CreateConsultation):Observable<ResDTO>{
  return this.http.post<ResDTO>(URL,payload)
 }
 getConsultationById(id:number):Observable<Consultation>{
  return this.http.get<Consultation>(URL+"/"+id)
 }
 updateConsultation(c:Consultation):Observable<ResDTO>{
    return this.http.put<ResDTO>(URL,c)
 }
 
}
