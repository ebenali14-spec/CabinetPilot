import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterLink, RouterOutlet } from '@angular/router';
import { MedicalRecService } from '../../services/medicalRecService/medical-rec-service';
import { MedicalRec } from '../../../../models/medical-rec';
import { AppointmentService } from '../../../patient/services/AppointmentService/appointment-service';
import { AppointmentDTO } from '../../../../models/appointment-generate-dto';

@Component({
  selector: 'app-medical-record-doc',
  imports: [RouterLink,],
  templateUrl: './medical-record-doc.html',
  styleUrl: './medical-record-doc.css',
})
export class MedicalRecordDoc implements OnInit {
  activatedR:ActivatedRoute=inject(ActivatedRoute)
  idPatient=0
   private router = inject(Router);
  medicalRecService:MedicalRecService=inject(MedicalRecService)

  patientId!: number;
  appSer:AppointmentService=inject(AppointmentService)
  dossier!:MedicalRec;
  errorMsg = '';
  create=false;
  appointments!:AppointmentDTO[]
   ngOnInit(): void {
     this.idPatient=this.activatedR.snapshot.params["idPatient"]
     this.medicalRecService.getMedicalRec(this.idPatient).subscribe({
      next:(res:MedicalRec)=>{
        this.dossier=res
        console.log(res)
        this.appSer.getAllAppointmentsByPatientId(this.idPatient).subscribe(d=>this.appointments=d.filter(a=>a.statut=="CONFIRME"))
      },error:(err:any)=>{
        console.log(err.error)
      }
     })
   }
   getState(){
    return localStorage.getItem("state")
   }
   createCHemin(){
    let state=localStorage.getItem("state")==='doctor'?'doc':localStorage.getItem("state")
    return `/${state}/medicalRec/new`
   }
   
   creerDossier(){

   }
   nouvelleConsultation(){
    
   }
   creerConsultationDepuisRdv(rdv:AppointmentDTO ){}

}
