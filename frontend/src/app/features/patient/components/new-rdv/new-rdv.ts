import { Component, inject, OnInit } from '@angular/core';
import { CreneauService } from '../../../staff/services/creneauService/creneau-service';
import { CreneauDTO } from '../../../../models/creneau-dto';
import { DatePipe } from '@angular/common';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';
import { AppointmentGenerateDTO } from '../../../../models/appointment-generate-dto';
import { AppointmentService } from '../../services/AppointmentService/appointment-service';
import { ResDTO } from '../../../../models/response-dto';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-new-rdv',
  imports: [DatePipe,RouterLink],
  templateUrl: './new-rdv.html',
  styleUrl: './new-rdv.css',
})
export class NewRdv implements OnInit{
  sucessMsg=""
  errorMsg=""
  router=inject(Router)
  listCreneauxDispo!:CreneauDTO[]
  appointmentService:AppointmentService=inject(AppointmentService)
  dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
  getIdPatient(){
    return Number(localStorage.getItem("id"))
  }
  getIdDoc(){
    this.dashSer.getDoctorId().subscribe(d=>{return d})

  }
  creneauService:CreneauService=inject(CreneauService)
  ngOnInit(): void {
     this.creneauService.getAllCreneaux().subscribe(creneaux => {
  this.listCreneauxDispo = creneaux.filter(c => c.disponible);
});
  }
  prendreRdv(c:CreneauDTO){
    const appoint: AppointmentGenerateDTO = {
    idCreneau: c.idDTO,
    idDoctor: c.doctorId,
    idPatient: this.getIdPatient()};
    console.log(appoint)
    this.appointmentService.addAppointment(appoint).subscribe({
      next:(res:ResDTO)=>{
        this.sucessMsg=res.message
        setTimeout(() => {this.router.navigate(["/patient/rdvs"])
          
        }, 1500);
      this.ngOnInit()
    },
        
        error:(err:ResDTO)=>{
          this.errorMsg=err.message
        }
    })
 

}
}