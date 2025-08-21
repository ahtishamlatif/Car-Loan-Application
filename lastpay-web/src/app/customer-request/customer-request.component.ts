// src/app/customer-request/customer-request.component.ts
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule, CurrencyPipe } from '@angular/common';
import { CustomerService } from '../services/customer.service';
import { CustomerRequest, CustomerResponseUI } from '../models/customer.model';

// Angular Material modules
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatTabsModule } from '@angular/material/tabs';
import { MatCardModule } from '@angular/material/card';

@Component({
  selector: 'app-customer-request',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatTabsModule,
    MatCardModule,
    CurrencyPipe
  ],
  templateUrl: './customer-request.component.html',
  styleUrls: ['./customer-request.component.scss']
})
export class CustomerRequestComponent {
  customer: CustomerRequest = { name: '', email: '', phone: '', carModel: '' };
  result: CustomerResponseUI | null = null;
  showSidebar = false;

  constructor(private customerService: CustomerService) {}

  submitRequest() {
    this.customerService.submitRequest(this.customer).subscribe({
      next: (res: any) => {
        console.log('API Response:', res);

        // ⚡ Fix: use res.data instead of the whole res
        this.result = {
          data: res.data ?? {}, // ensures data is not undefined
          success: res.success ?? true,
          message: res.message || 'Request submitted successfully!',
          errors: [],
          statusCode: res.statusCode || 200
        };

        this.showSidebar = true;
      },
      error: (err: any) => {
        console.error('Error submitting request:', err);

        this.result = {
          data: null,
          success: false,
          message: err?.error?.message || 'Something went wrong!',
          errors: err?.error?.errors || [err?.message || 'Unknown error'],
          statusCode: err?.status || 500
        };

        this.showSidebar = true;
      }
    });
  }

  closeSidebar() {
    this.showSidebar = false;
  }
}
