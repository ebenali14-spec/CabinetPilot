import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ConsultService } from '../../../doctor/services/consultService/consult-service';
import { Consultation } from '../../../../models/doctor';
import { ResDTO } from '../../../../models/response-dto';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ConsultationDTO } from '../../../../models/creneau-dto';

@Component({
  selector: 'app-details-consultation',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './details-consultation.html',
  styleUrl: './details-consultation.css',
})
export class DetailsCOnsultation implements OnInit {
activatedR:ActivatedRoute=inject(ActivatedRoute)
idconsult=0
editMode=false
errorMsg=""
sucessMsg=""
router=inject(Router)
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
  save() {
  this.sucessMsg = "";
  this.errorMsg = "";
  
  let cons: Consultation = this.form.value;
  cons.date = new Date().toISOString().split('T')[0];
  cons.idConsultation = this.consultation.idConsultation;


  cons.ordonnances = cons.ordonnances.map((o: any) => ({...o,  medicaments: o.medicaments
      .split(',')
      .map((m: string) => m.trim())
      .filter((m: string) => m.length > 0)
  }));

  console.log(cons);
  this.consultService.updateConsultation(cons).subscribe({
    next: (res) => { this.sucessMsg = res.message
      this.ngOnInit();
      setTimeout(()=>{history.back()},2000)
     },
    error: (err) => { this.errorMsg = err.error.message }
  });
}
  cancelEdit() {
  this.editMode = false;
  this.initForm(this.consultation); 
  this.form.disable();
}

}
