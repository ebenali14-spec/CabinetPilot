import { Component, inject, OnInit } from '@angular/core';
import { GestionProfil } from '../../../sharedAll/services/gestionProfil/gestion-profil';
import { Patient } from '../../../../models/patient';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-gestion-profil-patient',
  imports: [ReactiveFormsModule],
  templateUrl: './gestion-profil-patient.html',
  styleUrl: './gestion-profil-patient.css',
})
export class GestionProfilPatient implements OnInit {
  gestService:GestionProfil=inject(GestionProfil)
  patient!:Patient
  successMsg=""
  errorMsg=""
    form!: FormGroup;
  fb: FormBuilder = inject(FormBuilder);
  getId(){
    return Number(localStorage.getItem("id"))
  }
  ngOnInit(): void {
    this.gestService.getPatient(this.getId()).subscribe({
      next:(res)=>{
        this.patient=res
        console.log(res)
          this.form = this.fb.group({
      nom: [this.patient.nom, Validators.required],
      prenom: [this.patient.prenom, Validators.required],
      email: [this.patient.email, [Validators.required, Validators.email]],
      telephone: [this.patient.telephone,Validators.required],
      adresse: [this.patient.adresse,Validators.required],
      sexe: [this.patient.sexe,Validators.required],
      login:[this.patient.login,Validators.required],
      dateNaissance: [this.patient.dateNaissance,Validators.required]
    });
      },error:(err)=>{
        this.errorMsg=err.error.message
      }
    })
  }
  save(){
    let pat:Patient=this.form.value
    pat.id=this.patient.id
    pat.hasDossier=this.patient.hasDossier
    console.log(pat)
    this.gestService.gestionPatient(pat).subscribe({
      next:(res)=>{
        this.successMsg=res.message
        this.ngOnInit()
      },error:(err)=>{
        this.errorMsg=err.error.message;
      }
    })
  }

}
