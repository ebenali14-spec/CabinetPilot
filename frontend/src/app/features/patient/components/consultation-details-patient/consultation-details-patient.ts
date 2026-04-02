import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-consultation-details-patient',
  imports: [],
  templateUrl: './consultation-details-patient.html',
  styleUrl: './consultation-details-patient.css',
})
export class ConsultationDetailsPatient implements OnInit {
activatedR:ActivatedRoute=inject(ActivatedRoute)
idconsult=0
ngOnInit(): void {
  this.idconsult=this.activatedR.snapshot.params["cid"]
}
}
