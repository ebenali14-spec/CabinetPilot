import { Component, inject } from '@angular/core';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { FormHelper } from '../../../../helpers/form-helper';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MedicalRecService } from '../../services/medicalRecService/medical-rec-service';
import { CreateDossierDTO } from '../../../../models/medical-rec';
import { ResDTO } from '../../../../models/response-dto';

@Component({
  selector: 'app-creadte-medical-record',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './creadte-medical-record.html',
  styleUrl: './creadte-medical-record.css',
})
export class CreadteMedicalRecord {
  medicalRecService:MedicalRecService=inject(MedicalRecService)
  fb: FormBuilder = inject(FormBuilder);
  helper = FormHelper;
  acRoute:ActivatedRoute=inject(ActivatedRoute)
  idPatient=0
  form!: FormGroup;
    successmsg=""
    errorMsg=""
    router=inject(Router)
getState(){
  let st=localStorage.getItem("state");
  if(st==='doctor')
    return 'doc'
  return st
}
  ngOnInit() {
  
    this.idPatient=this.acRoute.snapshot.params["idPatient"]
    this.form = this.fb.group({
      groupeSanguin: ['', Validators.required],

      allergies: this.fb.array([]),
      antecedentsMedicaux: this.fb.array([]),
      maladiesChroniques: this.fb.array([])
    });
  }


  get allergies(): FormArray {
    return this.form.get('allergies') as FormArray;
  }

  get antecedents(): FormArray {
    return this.form.get('antecedentsMedicaux') as FormArray;
  }

  get maladies(): FormArray {
    return this.form.get('maladiesChroniques') as FormArray;
  }


  addAllergie() {
    this.allergies.push(this.fb.control('', Validators.required));
  }

  addAntecedent() {
    this.antecedents.push(this.fb.control('', Validators.required));
  }

  addMaladie() {
    this.maladies.push(this.fb.control('', Validators.required));
  }

  // ===== REMOVE =====
  removeAllergie(i: number) {
    this.allergies.removeAt(i);
  }

  removeAntecedent(i: number) {
    this.antecedents.removeAt(i);
  }

  removeMaladie(i: number) {
    this.maladies.removeAt(i);
  }

  onSubmit() {
      this.successmsg=""
    this.errorMsg=""
         

    let payload:CreateDossierDTO=this.form.value
    console.log(payload)
    this.medicalRecService.createMedicalRec(this.idPatient,payload).subscribe({
      next:(res:ResDTO)=>{
        this.successmsg=res.message
        setTimeout(()=>{this.router.navigate([`/${this.getState()}/medicalRec/${this.idPatient}`])},2000)

      },error:(err:ResDTO)=>{
        this.errorMsg=err.message
      }
    })

  }

}
