import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Patient } from '../../../../models/patient';
import { ResDTO } from '../../../../models/response-dto';
import { Doctor } from '../../../../models/doctor';
import { Staff } from '../../../../models/staff';
const URL="http://localhost:8090/gestionProfil"
@Injectable({
  providedIn: 'root',
})
export class GestionProfil {
  private readonly http:HttpClient=inject(HttpClient)
  getPatient(id:number):Observable<Patient>{
    return this.http.get<Patient>(URL+"/patient/"+id)
  }
  gestionPatient(patient:Patient):Observable<ResDTO>{
    return this.http.put<ResDTO>(URL+"/patient",patient)
  }
  getDoc(id:number):Observable<Doctor>{
    return this.http.get<Doctor>(URL+"/doctor/"+id)
  }
  gestionDoc(doc:Doctor):Observable<ResDTO>{
    return this.http.put<ResDTO>(URL+"/doctor",doc)
  }
  getStaff(id:number):Observable<Staff>{
    return this.http.get<Staff>(URL+"/staff/"+id)
  }
  gestionStaff(st:Staff):Observable<ResDTO>{
    return this.http.put<ResDTO>(URL+"/staff",st)
  }
  getPublic():Observable<Doctor>{
    return this.http.get<Doctor>(URL+"/public")
  }
}
