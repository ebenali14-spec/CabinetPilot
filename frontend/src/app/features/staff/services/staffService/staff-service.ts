import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Staff } from '../../../../models/staff';
import { Observable } from 'rxjs';
import { ResponseDTO } from '../../../../models/response-dto';
const URL="http://localhost:8090/staff"
@Injectable({
  providedIn: 'root',
})
export class StaffService {
 private readonly http:HttpClient=inject(HttpClient)
 addStaff(staff : Staff,docID:number):Observable<ResponseDTO<Staff>>{
  return this.http.post<ResponseDTO<Staff>>(URL+"/add/"+docID,staff)
 } 
 getAllStaff():Observable<Staff[]>{
  return this.http.get<Staff[]>(URL+"/all")
 }
 getStaffById(id : number):Observable<Staff>{
  return this.http.get<Staff>(URL+"/"+id);
 }
 updateStaff(staff:Staff):Observable<ResponseDTO<void>>{
  return this.http.post<ResponseDTO<void>>(URL+"/update",staff)
 }
 deleteStaff(id : number):Observable<boolean>{
  return this.http.delete<boolean>(URL+"/delete/"+id)
 }
}
