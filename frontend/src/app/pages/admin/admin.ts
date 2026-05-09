import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin',
  imports: [FormsModule, CommonModule],
  templateUrl: './admin.html',
  styleUrl: './admin.scss'
})
export class Admin implements OnInit {

  activeTab: 'cars' | 'bookings' | 'users' = 'cars';

  categoryId = 1;
  make = '';
  model = '';
  year: number | null = null;
  price: number | null = null;

  carId: number | null = null;
  status = 'AVAILABLE';

  userId: number | null = null;
  userStatus = 'ACTIVE';

  bookings: any[] = [];

  message = '';
  isError = false;

  private carApiUrl = 'http://localhost:8080/api/admin/cars';
  private bookingApiUrl = 'http://localhost:8080/api/admin/bookings';
  private userApiUrl = 'http://localhost:8080/api/admin/users';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.loadBookings();
  }

  setTab(tab: 'cars' | 'bookings' | 'users') {
    this.activeTab = tab;

    if (tab === 'bookings') {
      this.loadBookings();
    }
  }

  private getHeaders() {
    const token = localStorage.getItem('token');

    return new HttpHeaders({
      Authorization: `Bearer ${token}`
    });
  }

  createCar() {
    this.http.post(this.carApiUrl, {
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

    this.http.put(
      `${this.carApiUrl}/${this.carId}/status?status=${this.status}`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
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

  loadBookings() {
    this.http.get<any[]>(this.bookingApiUrl, {
      headers: this.getHeaders()
    }).subscribe({
      next: (response) => {
        this.bookings = response;
      },
      error: () => {
        this.message = 'Failed to load bookings';
        this.isError = true;
      }
    });
  }

  changeBookingStatus(bookingId: number, status: string) {
    this.http.put(
      `${this.bookingApiUrl}/${bookingId}/status?status=${status}`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Booking status updated';
        this.isError = false;

        const booking = this.bookings.find(
          b => b.bookingId === bookingId
        );

        if (booking) {
          booking.bookingStatus = status;
        }
      },
      error: () => {
        this.message = 'Failed to update booking';
        this.isError = true;
      }
    });
  }

  updateUserStatus() {
    if (!this.userId) {
      this.message = 'Enter user ID';
      this.isError = true;
      return;
    }

    this.http.put(
      `${this.userApiUrl}/${this.userId}/status?status=${this.userStatus}`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'User status updated successfully';
        this.isError = false;
      },
      error: () => {
        this.message = 'Failed to update user status';
        this.isError = true;
      }
    });
  }
}
