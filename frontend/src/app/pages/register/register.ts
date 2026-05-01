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

  constructor(private auth: Auth) {}

  onRegister() {
    this.auth.register(this.userEmail, this.userPassword).subscribe({
      next: (response) => {
        this.message = response.message;
        console.log(response);

        if (response.token) {
          localStorage.setItem('token', response.token);
        }
      },
      error: (error) => {
        console.error(error);
        this.message = 'Registration failed';
      }
    });
  }
}
