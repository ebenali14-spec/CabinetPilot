import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ConsultService } from '../../../doctor/services/consultService/consult-service';
import { Consultation } from '../../../../models/doctor';
import { ResDTO } from '../../../../models/response-dto';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-details-consultation',
  imports: [ReactiveFormsModule],
  templateUrl: './details-consultation.html',
  styleUrl: './details-consultation.css',
})
export class DetailsCOnsultation implements OnInit {
activatedR:ActivatedRoute=inject(ActivatedRoute)
idconsult=0
editMode=false
errorMsg=""
 form!: FormGroup;
  fb = inject(FormBuilder);
consultService=inject(ConsultService)
consultation!:Consultation
getState(){
  return localStorage.getItem("state")
}
ngOnInit(): void {
  this.errorMsg=""
  this.idconsult=this.activatedR.snapshot.params["cid"]
  this.consultService.getConsultationById(this.idconsult).subscribe({
    next:(res)=>{this.consultation=res
      this.initForm(res);
    },
    error:(err)=>{
      this.errorMsg=err.error.message
    }
  })
}
initForm(data: Consultation) {
    this.form = this.fb.group({
      motif: [data.motif, Validators.required],

      diagnostics: this.fb.array(
        data.diagnostics.map(d =>
          this.fb.group({
            code: [d.code, Validators.required],
            description: [d.description, Validators.required]
          })
        )
      ),

      notes: this.fb.array(
        data.notes.map(n =>
          this.fb.group({
            contenu: [n.contenu, Validators.required]
          })
        )
      ),

      ordonnances: this.fb.array(
        data.ordonnances.map(o =>
          this.fb.group({
            medicaments: [o.medicaments.join(', '), Validators.required]
          })
        )
      ),

      traitements: this.fb.array(
        data.traitements.map(t =>
          this.fb.group({
            description: [t.description, Validators.required],
            dateDebut: [t.dateDebut, Validators.required],
            dateFin: [t.dateFin, Validators.required],
            statut: [t.statut, Validators.required]
          })
        )
      )
    });
    this.form.disable();
  }
   get diagnostics() { return this.form.get('diagnostics') as FormArray; }
  get notes() { return this.form.get('notes') as FormArray; }
  get ordonnances() { return this.form.get('ordonnances') as FormArray; }
  get traitements() { return this.form.get('traitements') as FormArray; }

  // add/remove
  addDiagnostic() {
    this.diagnostics.push(this.fb.group({
      code: ['', Validators.required],
      description: ['', Validators.required]
    }));
  }

  removeDiagnostic(i: number) {
    this.diagnostics.removeAt(i);
  }

  addNote() {
    this.notes.push(this.fb.group({
      contenu: ['', Validators.required]
    }));
  }

  removeNote(i: number) {
    this.notes.removeAt(i);
  }

  addOrdonnance() {
    this.ordonnances.push(this.fb.group({
      medicaments: ['', Validators.required]
    }));
  }

  removeOrdonnance(i: number) {
    this.ordonnances.removeAt(i);
  }

  addTraitement() {
    this.traitements.push(this.fb.group({
      description: ['', Validators.required],
      dateDebut: ['', Validators.required],
      dateFin: ['', Validators.required],
      statut: ['EN_COURS', Validators.required]
    }));
  }

  removeTraitement(i: number) {
    this.traitements.removeAt(i);
  }
  enableEdit() {
    this.editMode = true;
    this.form.enable();
  }
  save(){

  }
  cancelEdit() {
  this.editMode = false;
  this.initForm(this.consultation); 
  this.form.disable();
}

}
