import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Patient } from '../../../../models/patient';
import { Observable } from 'rxjs';
import { ApiResponse } from '../../../../models/api-response';
import { LoginRequest } from '../../../../models/login-request';
import { User } from '../../../../models/user';
const URL="http://localhost:8090/auth"
@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly http:HttpClient=inject(HttpClient)

  register(p:Patient):Observable<ApiResponse>{
    return this.http.post<ApiResponse>(URL+"/patient/register",p)
  }
  loginPatient(l:LoginRequest):Observable<ApiResponse>{
    return this.http.post<ApiResponse>(URL+"/patient/login",l)
  }
   loginDocStaff(l:LoginRequest):Observable<ApiResponse>{
    return this.http.post<ApiResponse>(URL+"/docStaff/login",l)
  }
 
  
  
}
