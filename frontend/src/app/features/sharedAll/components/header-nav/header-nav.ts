import { Component, inject, OnInit } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from "@angular/router";
import { get } from 'http';

@Component({
  selector: 'app-header-nav',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './header-nav.html',
  styleUrl: './header-nav.css',
})
export class HeaderNav implements OnInit {
router:Router=inject(Router)
getState() {
  return localStorage.getItem("state") ?? "visiteur";
}
  ngOnInit(): void {
  }
  logout() {
  localStorage.clear();
  if(this.getState()==="visiteur")
  this.router.navigate(['public/loginPatients']);

else   this.router.navigate(['public/loginAdmin']);

}
goHome() {
 

  if (this.getState() === 'doctor') {
    this.router.navigate(['doc/dash']);
    return;
  }

  if (this.getState() === 'staff') {
    this.router.navigate(['staff/dash']);
    return;
  }

  if (this.getState() === 'patient') {
    this.router.navigate(['patient/dash']);
    return;
  }

  // visiteur
  this.router.navigate(['public/home']);
}

}
