import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

interface BookingResponse {
  bookingId: number;
  bookingType: string;
  scheduledTime: string;
  bookingStatus: string;
}

interface Car {
  carId: number;
  categoryId: number;
  make: string;
  model: string;
  year: number;
  price: number;
  listingStatus: string;
}

@Injectable({
  providedIn: 'root'
})
export class Booking {

  private bookingApiUrl = 'http://localhost:8080/api/bookings';
  private carApiUrl = 'http://localhost:8080/api/cars';
  private categoryApiUrl = 'http://localhost:8080/api/categories';
  private adminBookingApiUrl = 'http://localhost:8080/api/admin/bookings';

  constructor(private http: HttpClient) {}

  private getAuthHeaders(): HttpHeaders {
    const token = localStorage.getItem('token');

    return new HttpHeaders({
      Authorization: `Bearer ${token}`
    });
  }

  createBooking(
    carId: number,
    bookingType: string,
    scheduledTime: string
  ): Observable<BookingResponse> {

    return this.http.post<BookingResponse>(
      this.bookingApiUrl,
      {
        carId,
        bookingType,
        scheduledTime
      },
      {
        headers: this.getAuthHeaders()
      }
    );
  }

  getMyBookings(): Observable<any[]> {
    return this.http.get<any[]>(
      this.bookingApiUrl,
      {
        headers: this.getAuthHeaders()
      }
    );
  }

  getAvailableCars(): Observable<Car[]> {
    return this.http.get<Car[]>(
      `${this.carApiUrl}/available`
    );
  }

  getCategories(): Observable<any[]> {
    return this.http.get<any[]>(
      this.categoryApiUrl
    );
  }

  getAllBookings(): Observable<any[]> {
    return this.http.get<any[]>(
      this.adminBookingApiUrl,
      {
        headers: this.getAuthHeaders()
      }
    );
  }

  updateBookingStatus(
    bookingId: number,
    status: string
  ): Observable<any> {

    return this.http.put(
      `${this.adminBookingApiUrl}/${bookingId}/status?status=${status}`,
      {},
      {
        headers: this.getAuthHeaders()
      }
    );
  }
}
