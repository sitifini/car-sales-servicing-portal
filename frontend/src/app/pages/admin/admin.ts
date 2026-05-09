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

  categories: any[] = [];
  cars: any[] = [];

  categoryId: number | null = null;
  categoryName = '';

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
  private publicCarApiUrl = 'http://localhost:8080/api/cars';
  private categoryApiUrl = 'http://localhost:8080/api/categories';
  private adminCategoryApiUrl = 'http://localhost:8080/api/admin/categories';
  private bookingApiUrl = 'http://localhost:8080/api/admin/bookings';
  private userApiUrl = 'http://localhost:8080/api/admin/users';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.loadCategories();
    this.loadCars();
    this.loadBookings();
  }

  setTab(tab: 'cars' | 'bookings' | 'users') {
    this.activeTab = tab;

    if (tab === 'bookings') {
      this.loadBookings();
    }

    if (tab === 'cars') {
      this.loadCars();
      this.loadCategories();
    }
  }

  private getHeaders() {
    const token = localStorage.getItem('token');

    return new HttpHeaders({
      Authorization: `Bearer ${token}`
    });
  }

  loadCategories() {
    this.http.get<any[]>(this.categoryApiUrl).subscribe({
      next: (response) => {
        this.categories = response;
      },
      error: () => {
        this.message = 'Failed to load categories';
        this.isError = true;
      }
    });
  }

  createCategory() {
    if (!this.categoryName.trim()) {
      this.message = 'Enter category name';
      this.isError = true;
      return;
    }

    this.http.post(
      `${this.adminCategoryApiUrl}?categoryName=${this.categoryName}`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Category added successfully';
        this.isError = false;
        this.categoryName = '';
        this.loadCategories();
      },
      error: () => {
        this.message = 'Failed to add category';
        this.isError = true;
      }
    });
  }

  loadCars() {
    this.http.get<any[]>(this.publicCarApiUrl).subscribe({
      next: (response) => {
        this.cars = response;
      },
      error: () => {
        this.message = 'Failed to load cars';
        this.isError = true;
      }
    });
  }

  createCar() {
    if (!this.categoryId) {
      this.message = 'Please select a category';
      this.isError = true;
      return;
    }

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
        this.make = '';
        this.model = '';
        this.year = null;
        this.price = null;
        this.loadCars();
      },
      error: () => {
        this.message = 'Failed to add car';
        this.isError = true;
      }
    });
  }

  updateStatus() {
    if (!this.carId) {
      this.message = 'Please select a car';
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
        this.loadCars();
      },
      error: () => {
        this.message = 'Failed to update status';
        this.isError = true;
      }
    });
  }

  removeCar() {
    if (!this.carId) {
      this.message = 'Please select a car';
      this.isError = true;
      return;
    }

    this.http.put(
      `${this.carApiUrl}/${this.carId}/remove`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Car removed successfully';
        this.isError = false;
        this.carId = null;
        this.loadCars();
      },
      error: () => {
        this.message = 'Failed to remove car';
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

        const booking = this.bookings.find(b => b.bookingId === bookingId);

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
