import { Component, inject, OnInit } from '@angular/core';
import { PatientService } from '../../services/PatientService/patient-service';
import { Patient } from '../../../../models/patient';
import { RouterLink } from "@angular/router";

@Component({
  selector: 'app-patient-list',
  imports: [RouterLink],
  templateUrl: './patient-list.html',
  styleUrl: './patient-list.css',
})
export class PatientList implements OnInit {
  patSer=inject(PatientService)
  list!:Patient[]
  getState(){
    let st=localStorage.getItem("state")
    if( st=='doctor')
      return "doc"
    return st
  }
  ngOnInit(): void {
    this.patSer.getAllPatients().subscribe(d=>this.list=d)
  }

}
