import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { FormHelper } from '../../../../helpers/form-helper';
import { AuthService } from '../../services/authSerivce/auth-service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  formHelper=FormHelper
  router:Router=inject(Router)
  successMsg=""
  errorMsg=""
  authService:AuthService=inject(AuthService)
  fb:FormBuilder=inject(FormBuilder)
  cnxForm:FormGroup=this.fb.group({
    login:["",Validators.required],
    password:["",Validators.required]
  })
onSubmit(){
  this.successMsg=""
  this.errorMsg=""
  console.log(this.cnxForm.value)
  this.authService.loginPatient(this.cnxForm.value).subscribe({
    next:(res)=>{
      this.successMsg=res.message
       localStorage.setItem("state",res.role)
        localStorage.setItem("id",res.id.toString())
        this.router.navigate(["patient/dash"])
    },error:(err)=>{
       const body = err.error;
        this.errorMsg =
          typeof body === 'string' ? body : body?.message ?? 'Une erreur est survenue.';
      
    }
  })

}
}
