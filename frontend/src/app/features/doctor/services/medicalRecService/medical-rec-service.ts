import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ResDTO } from '../../../../models/response-dto';
import { HttpClient } from '@angular/common/http';
import { CreadteMedicalRecord } from '../../components/creadte-medical-record/creadte-medical-record';
import { CreateDossierDTO, MedicalRec } from '../../../../models/medical-rec';
import { modifyDossier } from '../../../../models/appointment-generate-dto';
const URL="http://localhost:8090/dossier"
@Injectable({
  providedIn: 'root',
})
export class MedicalRecService {
  private readonly http:HttpClient=inject(HttpClient)
  createMedicalRec(idPatient:number,record:CreateDossierDTO):Observable<ResDTO>{
    return this.http.post<ResDTO>(URL+"/creer/"+idPatient,record)
  }
  getMedicalRec(idPatient:number):Observable<MedicalRec>{
    return this.http.get<MedicalRec>(URL+"/patient/"+idPatient)
  }
  updateMedicalRec(idDossier: number,m:modifyDossier):Observable<ResDTO>{
    return this.http.post<ResDTO>(URL+"/update/"+idDossier,m)
  }
}
