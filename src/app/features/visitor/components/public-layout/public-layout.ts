import { Component } from '@angular/core';
import { RouterOutlet } from "@angular/router";
import { HeaderNav } from '../../../sharedAll/components/header-nav/header-nav';

@Component({
  selector: 'app-public-layout',
  imports: [RouterOutlet,HeaderNav],
  templateUrl: './public-layout.html',
  styleUrl: './public-layout.css',
})
export class PublicLayout {

}
