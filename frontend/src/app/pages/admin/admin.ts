import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin',
  imports: [FormsModule, CommonModule],
  templateUrl: './admin.html',
  styleUrl: './admin.scss'
})
export class Admin {
  categoryId = 1;
  make = '';
  model = '';
  year: number | null = null;
  price: number | null = null;

  carId: number | null = null;
  status = 'AVAILABLE';

  message = '';
  isError = false;

  private apiUrl = 'http://localhost:8080/api/admin/cars';

  constructor(private http: HttpClient) {}

  private getHeaders() {
    const token = localStorage.getItem('token');

    return new HttpHeaders({
      Authorization: `Bearer ${token}`
    });
  }

  createCar() {
    this.http.post(this.apiUrl, {
      categoryId: this.categoryId,
      make: this.make,
      model: this.model,
      year: this.year,
      price: this.price
    }, { headers: this.getHeaders() }).subscribe({
      next: () => {
        this.message = 'Car added successfully';
        this.isError = false;
      },
      error: () => {
        this.message = 'Failed to add car';
        this.isError = true;
      }
    });
  }

  updateStatus() {
    if (!this.carId) {
      this.message = 'Enter car ID';
      this.isError = true;
      return;
    }

    this.http.put(`${this.apiUrl}/${this.carId}/status?status=${this.status}`, {}, {
      headers: this.getHeaders()
    }).subscribe({
      next: () => {
        this.message = 'Car status updated successfully';
        this.isError = false;
      },
      error: () => {
        this.message = 'Failed to update status';
        this.isError = true;
      }
    });
  }
}
