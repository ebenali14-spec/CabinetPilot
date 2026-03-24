import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../services/authSerivce/auth-service';
import { Patient } from '../../../../models/patient';
import { Router } from '@angular/router';
import { dateNaissanceValidator } from '../../../../helpers/date-naissance.validator';
import { FormHelper } from '../../../../helpers/form-helper';

@Component({
  selector: 'app-sign-in',
  imports: [ReactiveFormsModule],
  templateUrl: './sign-in.html',
  styleUrl: './sign-in.css',
})
export class SignIn {
  successMsg=""
  errorMsg=""
  formHelper=FormHelper
  router:Router=inject(Router)
  authService:AuthService=inject(AuthService)
  private readonly fb = inject(FormBuilder);
  readonly signInForm:FormGroup = this.fb.group({
    nom: ['', [Validators.required]],
    prenom: ['', [Validators.required]],
    adresse: ['',Validators.required],
    dateNaissance: ['',[Validators.required,dateNaissanceValidator]],
    sexe: ['homme',Validators.required],
    email: ['', [Validators.required, Validators.email]],
    telephone: ['',[Validators.pattern(/^[0-9]$/),Validators.required,Validators.minLength(8),Validators.maxLength(8)]],
    login: ['', [Validators.required]],
    password: ['', [Validators.required, Validators.minLength(6)]],
  });

  onSubmit(){
    this.errorMsg = '';
    this.successMsg = '';
    let p:Patient=this.signInForm.value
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
