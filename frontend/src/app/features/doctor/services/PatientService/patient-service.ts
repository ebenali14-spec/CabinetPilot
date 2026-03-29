import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Patient } from '../../../../models/patient';
const URL="http://localhost:8090/patient"
@Injectable({
  providedIn: 'root',
})
export class PatientService {
  private readonly http=inject(HttpClient)
  getAllPatients():Observable<Patient[]>{
    return this.http.get<Patient[]>(URL+"/all")

  }
  
}
