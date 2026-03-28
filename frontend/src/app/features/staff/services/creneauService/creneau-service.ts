import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { GenerateCreneauDTO } from '../../../../models/generate-creneau-dto';
import { Observable } from 'rxjs';
import { CreneauDTO } from '../../../../models/creneau-dto';
import { ChangeDisponibility } from '../../../../models/change-disponibility';
const URL="http://localhost:8090/creneau"
@Injectable({
  providedIn: 'root',
})
export class CreneauService {
  private readonly http:HttpClient=inject(HttpClient)
   generateCreneaux(cr:GenerateCreneauDTO):Observable<any>{
    return this.http.post<any>(URL+"/generate",cr)
   }
   getAllCreneaux():Observable<CreneauDTO[]>{
    return this.http.get<CreneauDTO[]>(URL+"/all")
   }
   updateDisponibilite(payload: ChangeDisponibility):Observable<any> {
  return this.http.post<any>(URL+"/changeDisponibility",payload);
   }
}
