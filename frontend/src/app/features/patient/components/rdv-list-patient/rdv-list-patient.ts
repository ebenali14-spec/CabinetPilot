import { Component, inject, OnInit } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { AppointmentService } from '../../services/AppointmentService/appointment-service';
import { AppointmentDTO } from '../../../../models/appointment-generate-dto';
import { get } from 'http';
import { DatePipe, LowerCasePipe } from '@angular/common';

@Component({
  selector: 'app-rdv-list-patient',
  imports: [RouterLink,DatePipe,LowerCasePipe],
  templateUrl: './rdv-list-patient.html',
  styleUrl: './rdv-list-patient.css',
})
export class RdvListPatient implements OnInit {
  appSer:AppointmentService=inject(AppointmentService)
  list!:AppointmentDTO[]
   successMsg=""
  errorMsg=""
  getIDUser(){
    return Number(localStorage.getItem("id"))
  }
  ngOnInit(): void {
    this.appSer.getAllAppointmentsByPatientId(this.getIDUser()).subscribe(d=>{this.list=d})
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
