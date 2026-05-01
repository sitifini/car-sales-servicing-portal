import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Booking } from '../../services/booking';

@Component({
  selector: 'app-book',
  imports: [FormsModule],
  templateUrl: './book.html',
  styleUrl: './book.scss'
})
export class Book {
  carId = 1;
  bookingType = 'TEST_DRIVE';
  scheduledTime = '';
  message = '';

  constructor(private bookingService: Booking) {}

  onCreateBooking() {
    this.bookingService.createBooking(this.carId, this.bookingType, this.scheduledTime).subscribe({
      next: (response) => {
        this.message = `Booking created successfully. ID: ${response.bookingId}`;
        console.log(response);
      },
      error: (error) => {
        console.error(error);
        this.message = 'Failed to create booking';
      }
    });
  }
}
