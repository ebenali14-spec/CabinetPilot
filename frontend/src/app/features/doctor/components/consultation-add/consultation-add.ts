import { Component, inject, OnInit } from '@angular/core';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ConsultService } from '../../services/consultService/consult-service';
import { CreateConsultation } from '../../../../models/doctor';

@Component({
  selector: 'app-consultation-add',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './consultation-add.html',
  styleUrl: './consultation-add.css',
})
export class ConsultationAdd implements OnInit {
  activatedR:ActivatedRoute=inject(ActivatedRoute)
  idPatient=0;
  idAppoint=0;
  successMsg = '';
errorMsg = '';

private consultationService = inject(ConsultService);
private router = inject(Router);
   consultationForm!: FormGroup;
  fb:FormBuilder=inject(FormBuilder)
  ngOnInit(): void {
    this.idAppoint=this.activatedR.snapshot.params["idRdv"]
    this.idPatient=this.activatedR.snapshot.params["idPatient"]
       this.consultationForm = this.fb.group({
      motif: [''],
      appointmentId: [null],
      notes: this.fb.array([]),
      diagnostics: this.fb.array([]),
      ordonnances: this.fb.array([]),
      traitements: this.fb.array([])
    });
  }
 
 
  

  // GETTERS
  get notes() { return this.consultationForm.get('notes') as FormArray; }
  get diagnostics() { return this.consultationForm.get('diagnostics') as FormArray; }
  get ordonnances() { return this.consultationForm.get('ordonnances') as FormArray; }
  get traitements() { return this.consultationForm.get('traitements') as FormArray; }

  // NOTES
  addNote() { this.notes.push(this.fb.control('')); }
  removeNote(i: number) { this.notes.removeAt(i); }

  // DIAGNOSTICS
  addDiagnostic() {
    this.diagnostics.push(this.fb.group({
      description: [''],
      code: ['']
    }));
  }
  removeDiagnostic(i: number) { this.diagnostics.removeAt(i); }

  // ORDONNANCES
  addOrdonnance() {
    this.ordonnances.push(this.fb.group({
      medicaments: this.fb.array([])
    }));
  }
  removeOrdonnance(i: number) { this.ordonnances.removeAt(i); }

  getMedicaments(i: number) {
    return this.ordonnances.at(i).get('medicaments') as FormArray;
  }

  addMedicament(i: number) {
    this.getMedicaments(i).push(this.fb.control(''));
  }

  removeMedicament(i: number, j: number) {
    this.getMedicaments(i).removeAt(j);
  }

  // TRAITEMENTS
  addTraitement() {
    this.traitements.push(this.fb.group({
      description: [''],
      dateDebut: [''],
      dateFin: [''],
      statut: ['EN_COURS']
    }));
  }

  removeTraitement(i: number) {
    this.traitements.removeAt(i);
  }

  // SUBMIT
 



onSubmit() {
  const payload: CreateConsultation = {
    motif: this.consultationForm.value.motif,
    appointmentId: this.idAppoint,
    notes: this.consultationForm.value.notes,
    diagnostics: this.consultationForm.value.diagnostics,
    ordonnances: this.consultationForm.value.ordonnances,
    traitements: this.consultationForm.value.traitements
  };

  this.consultationService.createConsultation(payload).subscribe({
    next: (res) => {
      this.successMsg = res.message
      setTimeout(() => {
        this.router.navigate(['/doc/medicalRec/'+this.idPatient]);
      }, 1500);
    },
    error: (err) => {
      this.errorMsg = err.message;
    }
  });
}
  }



