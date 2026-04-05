import { Component, inject, OnInit } from '@angular/core';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';
import { DashDoc } from '../../../../models/doctor';
import { DatePipe } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dash-staff',
  imports: [DatePipe,RouterLink],
  templateUrl: './dash-staff.html',
  styleUrl: './dash-staff.css',
})
export class DashStaff implements OnInit {
  dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
  id:number=0
  infos!:DashDoc
  ngOnInit(): void {
    this.id=Number(localStorage.getItem("id")?? '0')
    this.dashSer.getStafftDash(this.id).subscribe({
      next:(u:DashDoc)=>{
        this.infos=u 
        console.log(u)
      },error:(err)=>{
        console.log(err.error)
      }
    })
    
  }
}