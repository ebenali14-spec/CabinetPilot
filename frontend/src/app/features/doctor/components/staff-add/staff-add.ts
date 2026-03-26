import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { FormHelper } from '../../../../helpers/form-helper';
import { Router, RouterLink } from '@angular/router';
import { StaffService } from '../../../staff/services/staffService/staff-service';
import { Staff } from '../../../../models/staff';

@Component({
  selector: 'app-staff-add',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './staff-add.html',
  styleUrl: './staff-add.css',
})
export class StaffAdd implements OnInit {
  fb:FormBuilder=inject(FormBuilder)
  successMsg=""
  errorMsg=""
  staffSer:StaffService=inject(StaffService)
  addForm!:FormGroup
  helper=FormHelper
   router:Router=inject(Router)
  getID(){
    return Number(localStorage.getItem("id"))
  }
  ngOnInit(): void {
    this.addForm = this.fb.group({
      nom: ['', [Validators.required, Validators.minLength(2)]],
      prenom: ['', [Validators.required, Validators.minLength(2)]],
      email: ['', [Validators.required, Validators.email]],
      login: ['', [Validators.required, Validators.minLength(4)]],
      telephone: ['', [
        Validators.required,
        Validators.pattern(/^[0-9]{8}$/) 
      ]],
      password:["",Validators.required],
      poste: ['', [Validators.required, Validators.minLength(3)]],
    });
  
  }
  onSubmit(){
    const staffVal:Staff=this.addForm.value
    this.staffSer.addStaff(staffVal,this.getID()).subscribe({
      next:(res)=>{
        this.successMsg=(res.message)
        this.addForm.reset()
        setTimeout(()=>{this.router.navigate(["/doc/staff"])},2000)
      },error:(err)=>{
        this.errorMsg=(err.error.message)
      }
    })

  }
  


}
