import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Booking } from '../../services/booking';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-book',
  imports: [FormsModule, CommonModule],
  templateUrl: './book.html',
  styleUrl: './book.scss'
})
export class Book implements OnInit {
  categories: any[] = [];
  cars: any[] = [];
  filteredCars: any[] = [];

  selectedCategoryId: number | null = null;
  carId: number | null = null;
  bookingType = 'TEST_DRIVE';
  scheduledTime = '';

  message = '';
  isError = false;
  loading = false;

  constructor(private bookingService: Booking) {}

  ngOnInit() {
    this.loadCategories();
    this.loadCars();
  }

  loadCategories() {
    this.bookingService.getCategories().subscribe({
      next: (response) => {
        this.categories = response;
      },
      error: () => {
        this.message = 'Failed to load categories';
        this.isError = true;
      }
    });
  }

  loadCars() {
    this.bookingService.getAvailableCars().subscribe({
      next: (response) => {
        this.cars = response;
        this.filteredCars = response;
      },
      error: (error) => {
      this.message = error.error || 'Failed to load cars';
      this.isError = true;
    }
    });
  }

  filterCars() {
    this.carId = null;

    if (!this.selectedCategoryId) {
      this.filteredCars = this.cars;
      return;
    }

    this.filteredCars = this.cars.filter(
      car => car.categoryId === this.selectedCategoryId
    );
  }

  onCreateBooking() {
    if (!this.carId) {
      this.message = 'Please select a car';
      this.isError = true;
      return;
    }

    if (!this.scheduledTime) {
      this.message = 'Please select a scheduled time';
      this.isError = true;
      return;
    }

    this.loading = true;

    this.bookingService.createBooking(
      this.carId,
      this.bookingType,
      this.scheduledTime
    ).subscribe({
      next: (response) => {
        this.loading = false;
        this.message = `Booking created successfully. ID: ${response.bookingId}`;
        this.isError = false;
      },
      error: (error) => {
        this.loading = false;
        if (error.error) {
          this.message = error.error;
        } else {
          this.message = 'Failed to create booking';
        }

        this.isError = true;
      }
    });
  }
}
