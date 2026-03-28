import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateConsultation } from '../../../../models/doctor';
import { HttpClient } from '@angular/common/http';
const URL="http://localhost:8090/consultation"
@Injectable({
  providedIn: 'root',
})
export class ConsultService {
  private readonly http:HttpClient=inject(HttpClient)
 createConsultation(payload:CreateConsultation):Observable<any>{
  return this.http.post<any>(URL+"/creer",payload)
 }
}
