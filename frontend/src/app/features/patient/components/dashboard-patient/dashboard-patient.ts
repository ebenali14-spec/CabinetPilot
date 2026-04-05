import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../../visitor/services/authSerivce/auth-service';
import { User } from '../../../../models/user';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';
import { DashboardDTO } from '../../../../models/dashboard-dto';
import { DatePipe, LowerCasePipe } from '@angular/common';

@Component({
  selector: 'app-dashboard-patient',
  imports: [RouterLink,LowerCasePipe,DatePipe],
  templateUrl: './dashboard-patient.html',
  styleUrl: './dashboard-patient.css',
})
export class DashboardPatient implements OnInit {
  dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
  id:number=0
  infos!:DashboardDTO
  ngOnInit(): void {
    this.id=Number(localStorage.getItem("id")?? '0')
    this.dashSer.getPatientDash(this.id).subscribe({
      next:(u:DashboardDTO)=>{
        this.infos=u 
        console.log(u)
      },error:(err)=>{
        console.log(err.error.message)
      }
    })
    
  }

}
