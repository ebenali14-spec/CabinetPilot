import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from "@angular/router";
import { Doctor } from '../../../../models/doctor';
import { GestionProfil } from '../../../sharedAll/services/gestionProfil/gestion-profil';

@Component({
  selector: 'app-home',
  imports: [RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home implements OnInit{
    doctor!: Doctor;
    errorMsg=""
      gestService: GestionProfil = inject(GestionProfil);
      ngOnInit(): void {
        this.gestService.getPublic().subscribe({
      next: (res) => {
        this.doctor = res;
      },error:(err)=>{
        this.errorMsg=err.error.message
      }
    })
  }
}
