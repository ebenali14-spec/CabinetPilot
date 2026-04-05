import { Component, inject, OnInit } from '@angular/core';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';
import { DashDoc } from '../../../../models/doctor';
import { DatePipe, KeyValuePipe } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard-doc',
  imports: [DatePipe,RouterLink
  ],
  templateUrl: './dashboard-doc.html',
  styleUrl: './dashboard-doc.css',
})
export class DashboardDoc implements OnInit {
  dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
  id:number=0
  infos!:DashDoc
  ngOnInit(): void {
    this.id=Number(localStorage.getItem("id")?? '0')
    this.dashSer.getDoctortDash(this.id).subscribe({
      next:(u:DashDoc)=>{
        this.infos=u 
        console.log(u)
      },error:(err)=>{
        console.log(err.error)
      }
    })
    
  }
}