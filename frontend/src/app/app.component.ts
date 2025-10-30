import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {CustomerListComponent} from './customers/customer-list-component/customer-list.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CustomerListComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  title = 'orders';
}
