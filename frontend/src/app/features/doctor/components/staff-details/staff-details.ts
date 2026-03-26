import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { FormHelper } from '../../../../helpers/form-helper';
import { StaffService } from '../../../staff/services/staffService/staff-service';
import { Staff } from '../../../../models/staff';
import { ResponseDTO } from '../../../../models/response-dto';

@Component({
  selector: 'app-staff-details',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './staff-details.html',
  styleUrl: './staff-details.css',
})
export class StaffDetails implements OnInit{
  idStaff:number=0
  ac:ActivatedRoute=inject(ActivatedRoute)
  fb: FormBuilder = inject(FormBuilder);
  staffForm!: FormGroup;
  helper = FormHelper;
  staffSer:StaffService=inject(StaffService)
  staff!:Staff
  successMsg=""
  errorMsg=""
  router:Router=inject(Router)

ngOnInit(): void {
  

  this.idStaff=this.ac.snapshot.params['id']
  this.staffSer.getStaffById(this.idStaff).subscribe(d=>{this.staff=d
  this.staffForm = this.fb.group({
      nom: [this.staff.nom, Validators.required],
      prenom: [this.staff.prenom, Validators.required],
      email: [this.staff.email, [Validators.required, Validators.email]],
      login: [this.staff.login, Validators.required],
      telephone: [this.staff.telephone, [Validators.required, Validators.pattern(/^\d{8}$/)]],
      poste: [this.staff.poste, Validators.required]
    });
  })
}
onSubmit(){
   this.successMsg=""
  this.errorMsg=""
const stValue:Staff=this.staffForm.value
stValue.idUser=this.staff.idUser
this.staffSer.updateStaff(stValue).subscribe({
next:(res:ResponseDTO<void>)=>{
  this.successMsg=res.message;
  this.staffForm.reset()
  setTimeout(()=>{this.router.navigate(["/doc/staff"])},2000)
},error:(err)=>{
  this.errorMsg=err.error.message
}
})
}


}
