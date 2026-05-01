import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-register',
  imports: [FormsModule],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register {
  userEmail = '';
  userPassword = '';
  message = '';
  isError = false;
  loading = false;

  constructor(private auth: Auth) {}

  onRegister() {
    this.loading = true;

    this.auth.register(this.userEmail, this.userPassword).subscribe({
      next: (response) => {
        this.loading = false;
        this.message = response.message;
        this.isError = false;

        if (response.token) {
          localStorage.setItem('token', response.token);
        }
      },
      error: () => {
        this.loading = false;
        this.message = 'Registration failed';
        this.isError = true;
      }
    });
  }
}
