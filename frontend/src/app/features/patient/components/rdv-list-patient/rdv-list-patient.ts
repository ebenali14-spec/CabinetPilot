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
  getIDUser(){
    return Number(localStorage.getItem("id"))
  }
  ngOnInit(): void {
    this.appSer.getAllAppointmentsByPatientId(this.getIDUser()).subscribe(d=>{this.list=d})
  }

}
