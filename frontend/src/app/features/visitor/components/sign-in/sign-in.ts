import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../services/authSerivce/auth-service';
import { Patient } from '../../../../models/patient';
import { Router, RouterLink } from '@angular/router';
import { dateNaissanceValidator } from '../../../../helpers/date-naissance.validator';
import { FormHelper } from '../../../../helpers/form-helper';
import { DashboardServiceAllUsers } from '../../../sharedAll/services/dashboardServiceAllUsers/dashboard-service-all-users';

@Component({
  selector: 'app-sign-in',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './sign-in.html',
  styleUrl: './sign-in.css',
})
export class SignIn implements OnInit {
  successMsg=""
  errorMsg=""
  dashSer:DashboardServiceAllUsers=inject(DashboardServiceAllUsers)
  formHelper=FormHelper
  router:Router=inject(Router)
  idDoc:number=0;
  authService:AuthService=inject(AuthService)
  private readonly fb = inject(FormBuilder);
  readonly signInForm:FormGroup = this.fb.group({
    nom: ['', [Validators.required]],
    prenom: ['', [Validators.required]],
    adresse: ['',Validators.required],
    dateNaissance: ['',[Validators.required,dateNaissanceValidator]],
    sexe: ['homme',Validators.required],
    email: ['', [Validators.required, Validators.email]],
    telephone: ['',[Validators.pattern(/^[0-9]{8}$/),Validators.required]],
    login: ['', [Validators.required]],
    password: ['', [Validators.required, Validators.minLength(6)]],
  });
ngOnInit(): void {
  this.dashSer.getDoctorId().subscribe(d=>{this.idDoc=d})
}

  onSubmit(){
    this.errorMsg = '';
    this.successMsg = '';
    let p:Patient=this.signInForm.value
    p.idDoctor=4;
    console.log(p)
    this.authService.register(p).subscribe({
      next:(res)=>{
        this.errorMsg = '';
        this.successMsg = res.message;
        localStorage.setItem("state",res.role)
        localStorage.setItem("id",res.id.toString())
        this.router.navigate(["patient/dash"])
      },
      error:(err)=>{
        this.successMsg = '';
        const body = err.error;
        this.errorMsg =
          typeof body === 'string' ? body : body?.message ?? 'Une erreur est survenue.';
      }
    })

  }
}
