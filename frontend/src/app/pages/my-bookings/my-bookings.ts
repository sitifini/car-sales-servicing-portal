import { Component, OnInit } from '@angular/core';
import { Booking } from '../../services/booking';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-my-bookings',
  imports: [CommonModule],
  templateUrl: './my-bookings.html',
  styleUrl: './my-bookings.scss'
})
export class MyBookings implements OnInit {
  bookings: any[] = [];
  message = '';

  constructor(private bookingService: Booking) {}

  ngOnInit() {
    this.loadBookings();
  }

  loadBookings() {
    this.bookingService.getMyBookings().subscribe({
      next: (response) => {
        this.bookings = response;
      },
      error: (error) => {
        console.error(error);
        this.message = 'Failed to load bookings';
      }
    });
  }
}
