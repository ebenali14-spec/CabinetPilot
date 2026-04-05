import { Component, inject, OnInit,  } from '@angular/core';
import { GestionProfil } from '../../../sharedAll/services/gestionProfil/gestion-profil';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Staff } from '../../../../models/staff';
import { RouterLink } from '@angular/router';
@Component({
  selector: 'app-gestion-profil-staff',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './gestion-profil-staff.html',
  styleUrl: './gestion-profil-staff.css',
})
export class GestionProfilStaff implements OnInit {

  gestService: GestionProfil = inject(GestionProfil);
  fb: FormBuilder = inject(FormBuilder);

  staff!: Staff;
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
      poste: ['', Validators.required]
    });

  
    this.gestService.getStaff(this.getId()).subscribe({
      next: (res) => {
        this.staff = res;
        console.log(res);

  
        this.form.patchValue({
          nom: res.nom,
          prenom: res.prenom,
          email: res.email,
          telephone: res.telephone,
          login: res.login,
          poste: res.poste
        });
      },
      error: (err) => {
        this.errorMsg = err.error.message;
      }
    });
  }

  save() {

    let st: Staff = this.form.value;

 
    st.idUser = this.staff.idUser;
    st.role = this.staff.role;

    console.log(st);

    this.gestService.gestionStaff(st).subscribe({
      next: (res) => {
        this.successMsg = res.message;
        this.ngOnInit();
        console.log(this.successMsg)
      },
      error: (err) => {
        this.errorMsg = err.error.message;
      }
    });
  }
}
