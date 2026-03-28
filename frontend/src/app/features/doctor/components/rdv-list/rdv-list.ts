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

}
