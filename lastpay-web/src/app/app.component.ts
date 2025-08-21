import { Component } from '@angular/core';
import { CustomerRequestComponent } from './customer-request/customer-request.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CustomerRequestComponent],  
  template: '<app-customer-request></app-customer-request>'
})
export class AppComponent {}