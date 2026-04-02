import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MedicalRecService } from '../../services/medicalRecService/medical-rec-service';
import { MedicalRec } from '../../../../models/medical-rec';
import { AppointmentService } from '../../../patient/services/AppointmentService/appointment-service';
import { AppointmentDTO } from '../../../../models/appointment-generate-dto';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ResDTO } from '../../../../models/response-dto';
import { DatePipe, LowerCasePipe } from '@angular/common';
import { FormHelper } from '../../../../helpers/form-helper';

@Component({
  selector: 'app-medical-record-doc',
  imports: [RouterLink, ReactiveFormsModule,DatePipe,LowerCasePipe],
  templateUrl: './medical-record-doc.html',
  styleUrl: './medical-record-doc.css',
})
export class MedicalRecordDoc implements OnInit {
  activatedR: ActivatedRoute = inject(ActivatedRoute);
  idPatient = 0;
  helper=FormHelper
  private router = inject(Router);
  medicalRecService: MedicalRecService = inject(MedicalRecService);
  appSer: AppointmentService = inject(AppointmentService);
  dossier!: MedicalRec;
  errorMsg = '';
  create = false;
  modif = false;
  fb = inject(FormBuilder);
  editForm!: FormGroup;
  appointments!: AppointmentDTO[];
successMsg=""
  ngOnInit(): void {
    this.idPatient = this.activatedR.snapshot.params['idPatient'];
    this.medicalRecService.getMedicalRec(this.idPatient).subscribe({
      next: (res: MedicalRec) => {
        this.dossier = res;
        console.log(res);
        this.appSer.getAllAppointmentsByPatientId(this.idPatient).subscribe((d) => {
          this.appointments = d;
      this.editForm = this.fb.group({
  groupeSanguin: [this.dossier.groupeSanguin, Validators.required],
  allergies: this.fb.array(
    this.dossier.allergies.map((a) => this.fb.control(a, Validators.required))
  ),
  antecedentsMedicaux: this.fb.array(
    this.dossier.antecedentsMedicaux.map((a) => this.fb.control(a, Validators.required))
  ),
  maladiesChroniques: this.fb.array(
    this.dossier.maladiesChroniques.map((a) => this.fb.control(a, Validators.required))
  ),
});
        });
      },
      error: (err: any) => {
        console.log(err.error);
      },
    });
  }

  // Helper pour caster en FormArray — résout le bug .controls
  getFormArray(name: string): FormArray {
    return this.editForm.get(name) as FormArray;
  }

  addItem(name: string): void {
    this.getFormArray(name).push(this.fb.control('',Validators.required));
  }

  removeItem(name: string, index: number): void {
    this.getFormArray(name).removeAt(index);
  }

  getState() {
    return  localStorage.getItem('state') === 'doctor'
        ? 'doc'
        : localStorage.getItem('state');
  }

  createCHemin() {
  
     
    return `/${this.getState()}/medicalRec/new`;
  }

  creerDossier() {}

  nouvelleConsultation() {}

  creerConsultationDepuisRdv(rdv: AppointmentDTO) {}

  onUpdate() {
    this.successMsg=""
    this.errorMsg=""
    console.log(this.dossier.idDossier)
  this.medicalRecService.updateMedicalRec(this.dossier.idDossier,this.editForm.value).subscribe({
    next:(res:ResDTO)=>{
      this.successMsg=res.message
      this.ngOnInit()
      setTimeout(()=>{this.successMsg=""},1500)
      this.modif=false
    },error:(err:ResDTO)=>{
      this.errorMsg=err.message
    }
  })
  
   }
}