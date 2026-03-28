import { HttpClient } from '@angular/common/http';
import { inject, Inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

const URL="http://localhost:8090/dashboard"
@Injectable({
  providedIn: 'root',
})
export class DashboardServiceAllUsers {
  private readonly http:HttpClient=inject(HttpClient)
  getPatientDash(id:number):Observable<any>{
    return this.http.get<any>(URL+"/patient/"+id)
  }
  getDoctorId():Observable<number>{
    return this.http.get<number>(URL+"/docId")
  }

  
}
