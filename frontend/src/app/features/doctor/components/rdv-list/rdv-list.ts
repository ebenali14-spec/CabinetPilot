import { Component, inject, OnInit } from '@angular/core';
import { AppointmentService } from '../../../patient/services/AppointmentService/appointment-service';
import { AppointmentDTO } from '../../../../models/appointment-generate-dto';
import { DatePipe, LowerCasePipe } from '@angular/common';
import { RouterLink } from "@angular/router";
import { get } from 'http';
import { stat } from 'fs';

@Component({
  selector: 'app-rdv-list',
  imports: [DatePipe, LowerCasePipe, RouterLink],
  templateUrl: './rdv-list.html',
  styleUrl: './rdv-list.css',
})
export class RdvList implements OnInit {
  appSer:AppointmentService=inject(AppointmentService)
  list!:AppointmentDTO[]
  successMsg=""
  errorMsg=""
  getState(){
    return localStorage.getItem("state")
  }
  urlChemin(){
    let state=this.getState()
    if (state==="doctor") state="doc"
    return "/"+state+"/medicalRec"
  }
  ngOnInit(): void {
    this.appSer.getAllApointments().subscribe(d=>{this.list=d
       console.log (this.urlChemin())
    })
   
  }
annuler(a:AppointmentDTO){
   this.successMsg=""
  this.errorMsg=""
  this.appSer.cancelAppointment(a.id).subscribe({
    next:(res)=>{
      this.successMsg=res.message
      this.ngOnInit()
      setTimeout(()=>{this.successMsg=""},1500)
    },error:(err)=>{
      this.errorMsg=err.message
    }
  })
}
delete(a:AppointmentDTO){
   this.successMsg=""
  this.errorMsg=""
  this.appSer.deleteAppoint(a.id).subscribe({
    next:(res)=>{
      this.successMsg=res.message
      this.ngOnInit()
      setTimeout(()=>{this.successMsg=""},1500)
    },error:(err)=>{
      this.errorMsg=err.message
    }
  })

}
}


