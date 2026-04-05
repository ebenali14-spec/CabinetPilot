import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { dateNaissanceValidator } from '../../../../helpers/date-naissance.validator';
import { creneauDateValidator } from '../../../../helpers/creneau-date.validator';
import { FormHelper } from '../../../../helpers/form-helper';
import { CreneauService } from '../../services/creneauService/creneau-service';
import { GenerateCreneauDTO } from '../../../../models/generate-creneau-dto';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-new-creneau',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './new-creneau.html',
  styleUrl: './new-creneau.css',
})
export class NewCreneau implements OnInit {
 form!: FormGroup;
 successMsg=""
 errorMsg=""
 router=inject(Router)
 fb:FormBuilder=inject(FormBuilder)
helper=FormHelper
cnreauService:CreneauService=inject(CreneauService)
dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
idDoc=0
  ngOnInit(): void {
    this.dashSer.getDoctorId().subscribe(d=>{this.idDoc=d
      this.form = this.fb.group({
      doctorId: [this.idDoc, Validators.required],
      jour: [new Date().toISOString().split('T')[0], [Validators.required,creneauDateValidator()]],
      heureDebut: [null, Validators.required],
      heureFin: [null, Validators.required],
      duree: [20, Validators.required],
      pause: [10]
    });
    
    })
     
  }
  onSubmit(){
    this.successMsg=""
    this.errorMsg=""
    let generateDTO:GenerateCreneauDTO=this.form.value
    generateDTO.doctorId=this.idDoc
    this.cnreauService.generateCreneaux(generateDTO).subscribe({
      next:(res)=>{this.successMsg=" Vos créneaux sont ajoutés avec succès"
        this.form.reset()
        setTimeout(()=>{this.router.navigate(["/staff/availability"])},2000)
      },
      error:(err)=>this.errorMsg=err.error

    })

  }

}
