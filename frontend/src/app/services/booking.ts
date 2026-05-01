import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

interface BookingResponse {
  bookingId: number;
  carId: number;
  bookingType: string;
  scheduledTime: string;
  bookingStatus: string;
}

@Injectable({
  providedIn: 'root'
})
export class Booking {
  private apiUrl = 'http://localhost:8080/api/bookings';

  constructor(private http: HttpClient) {}

  createBooking(carId: number, bookingType: string, scheduledTime: string): Observable<BookingResponse> {
    const token = localStorage.getItem('token');

    const headers = new HttpHeaders({
      Authorization: `Bearer ${token}`
    });

    return this.http.post<BookingResponse>(this.apiUrl, {
      carId,
      bookingType,
      scheduledTime
    }, { headers });
  }
  getMyBookings(): Observable<BookingResponse[]> {
  const token = localStorage.getItem('token');

  const headers = new HttpHeaders({
    Authorization: `Bearer ${token}`
  });

  return this.http.get<BookingResponse[]>(this.apiUrl, { headers });
}

}
