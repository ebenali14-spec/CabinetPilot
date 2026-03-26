import { Component, inject, OnInit } from '@angular/core';
import { Router, RouterEvent, RouterLink, RouterOutlet } from '@angular/router';
import { StaffService } from '../../../staff/services/staffService/staff-service';
import { Staff } from '../../../../models/staff';

@Component({
  selector: 'app-staff-list',
  imports: [RouterLink],
  templateUrl: './staff-list.html',
  styleUrl: './staff-list.css',
})
export class StaffList implements OnInit {
  staffSer:StaffService=inject(StaffService)
  staffList!:Staff[]
   router:Router=inject(Router)
  ngOnInit(): void {
    this.staffSer.getAllStaff().subscribe(data=>this.staffList=data)
  }
  onDelete(id:number){
  this.staffSer.deleteStaff(id).subscribe(d=>{
    if(d)
      this.ngOnInit()
  })
}

}
