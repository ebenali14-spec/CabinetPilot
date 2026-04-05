import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { GestionProfil } from '../../../sharedAll/services/gestionProfil/gestion-profil';
import { Doctor } from '../../../../models/doctor';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-gestion-profil-doc',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './gestion-profil-doc.html',
  styleUrl: './gestion-profil-doc.css',
})
export class GestionProfilDoc implements OnInit {

  gestService: GestionProfil = inject(GestionProfil);
  fb: FormBuilder = inject(FormBuilder);

  doctor!: Doctor;
  form!: FormGroup;

  successMsg = "";
  errorMsg = "";

  getId() {
    return Number(localStorage.getItem("id"));
  }
  ngOnInit(): void {

  
    this.form = this.fb.group({
      nom: ['', Validators.required],
      prenom: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      telephone: ['', Validators.required],
      login: ['', Validators.required],
      specialite: ['', Validators.required],
      numeroOrdre: ['', Validators.required],
      adresse: ['', Validators.required],
      description: ['', Validators.required],
      telephoneCabinet: ['',Validators.required]
    });

    
    this.gestService.getDoc(this.getId()).subscribe({
      next: (res) => {
        this.doctor = res;
        console.log(res);

        this.form.patchValue({
          nom: res.nom,
          prenom: res.prenom,
          email: res.email,
          telephone: res.telephone,
          login: res.login,
          specialite: res.specialite,
          numeroOrdre: res.numeroOrdre,
          adresse: res.adresse,
          description: res.description,
          telephoneCabinet: res.telephoneCabinet
        });
      },
      error: (err) => {
        this.errorMsg = err.error.message;
      }
    });
  }

  save() {
    let doc: Doctor = this.form.value;
    doc.idUser = this.doctor.idUser;
    doc.idCabinet = this.doctor.idCabinet;

    console.log(doc);

    this.gestService.gestionDoc(doc).subscribe({
      next: (res) => {
        this.successMsg = res.message;
        this.ngOnInit();
      },
      error: (err) => {
        this.errorMsg = err.error.message;
      }
    });
  }

}
