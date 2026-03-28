import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from "@angular/router";
import { CreneauService } from '../../services/creneauService/creneau-service';
import { CreneauDTO } from '../../../../models/creneau-dto';
import { DatePipe, KeyValuePipe } from '@angular/common';
import { ChangeDisponibility } from '../../../../models/change-disponibility';

@Component({
  selector: 'app-availability',
  imports: [RouterLink,DatePipe,KeyValuePipe],
  templateUrl: './availability.html',
  styleUrl: './availability.css',
})
export class Availability implements OnInit {
  sucessMsg=""
  Object=Object
  errorMsg=""
  listCreneaux!:CreneauDTO[]
  groupedCreneaux: { [key: string]: CreneauDTO[] } = {};
  cnreauService:CreneauService=inject(CreneauService)
  ngOnInit(): void {
    this.cnreauService.getAllCreneaux().subscribe(d=>{this.listCreneaux=d
      this.groupByJour();
    })
  }
groupByJour() {
  this.groupedCreneaux = this.listCreneaux.reduce((acc, c) => {
    if (!acc[c.jour]) {
      acc[c.jour] = [];
    }
    acc[c.jour].push(c);
    return acc;
  }, {} as { [key: string]: CreneauDTO[] });
}
toggleDisponibilite(creneau: CreneauDTO) {
  const payload: ChangeDisponibility = {
    idDTO: creneau.idDTO,
    disponible: !creneau.disponible 
  };

this.cnreauService.updateDisponibilite(payload).subscribe({
    next: (res) => {
      this.sucessMsg =res.message  
      this.errorMsg = '';          
      this.ngOnInit(); 
       setTimeout(()=>{this.sucessMsg=""},3000)          
    },
    error: (err) => {
      this.errorMsg = err.error
      this.sucessMsg = ''; 
       setTimeout(()=>{this.errorMsg=""},3000)      
    }
  });
}


}
