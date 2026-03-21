import { Component, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive } from "@angular/router";

@Component({
  selector: 'app-header-nav',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './header-nav.html',
  styleUrl: './header-nav.css',
})
export class HeaderNav implements OnInit {
state:string=""
  ngOnInit(): void {
    this.state=localStorage.getItem("state") || "visiteur"
  }

}
