import { Routes } from '@angular/router';

import { Login } from './pages/login/login';
import { Register } from './pages/register/register';
import { Book } from './pages/book/book';
import { MyBookings } from './pages/my-bookings/my-bookings';
import { Admin } from './pages/admin/admin';

import { authGuard } from './guards/auth-guard';
import { adminGuard } from './guards/admin-guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  // Public routes
  { path: 'login', component: Login },
  { path: 'register', component: Register },

  // Authenticated user routes
  { path: 'book', component: Book, canActivate: [authGuard] },
  { path: 'my-bookings', component: MyBookings, canActivate: [authGuard] },

  // Admin-only route
  { path: 'admin', component: Admin, canActivate: [adminGuard] },

  // Fallback route
  { path: '**', redirectTo: 'login' }
];
