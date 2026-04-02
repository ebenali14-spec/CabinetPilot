import { Component, inject, OnInit } from '@angular/core';
import { MedicalRec } from '../../../../models/medical-rec';
import { AppointmentDTO } from '../../../../models/appointment-generate-dto';
import { MedicalRecService } from '../../../doctor/services/medicalRecService/medical-rec-service';
import { AppointmentService } from '../../services/AppointmentService/appointment-service';
import { DatePipe, LowerCasePipe } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-medical-record-patient',
  imports: [DatePipe,RouterLink,LowerCasePipe],
  templateUrl: './medical-record-patient.html',
  styleUrl: './medical-record-patient.css',
})
export class MedicalRecordPatient implements OnInit {
idPatient = 0;
  dossier!: MedicalRec;
  appointments: AppointmentDTO[] = [];
   medicalRecService = inject(MedicalRecService);
  appSer = inject(AppointmentService);
  ngOnInit(): void {
    this.idPatient=Number(localStorage.getItem("id"))

    this.medicalRecService.getMedicalRec(this.idPatient).subscribe({
      next: (res) => {
        this.dossier = res;

        this.appSer.getAllAppointmentsByPatientId(this.idPatient)
          .subscribe(d => this.appointments = d);
      }
    });
  }
}
