// src/app/models/customer.model.ts
export interface CustomerRequest {
  name: string;
  email: string;
  phone: string;
  carModel: string;
}

export interface CustomerResponse {
  name: string;
  email: string;
  phone: string;
  car: { model: string; price: number; specs: string };
  insurance: { premium: number };
  bank: { approved: boolean; loanAmount: number };
}
export interface CustomerResponseUI {
  data: CustomerResponse | null;
  success: boolean;
  message: string;
  errors?: string[]; // optional validation errors
  statusCode?: number;
}