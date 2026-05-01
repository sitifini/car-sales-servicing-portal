import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.scss'
})
export class Login {
  userEmail = '';
  userPassword = '';
  message = '';

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  onLogin() {
    this.auth.login(this.userEmail, this.userPassword).subscribe({
      next: (response) => {
        this.message = response.message;

        if (response.token) {
          this.auth.saveToken(response.token);
          this.router.navigate(['/book']);
        }
      },
      error: (error) => {
        console.error(error);
        this.message = 'Login failed';
      }
    });
  }
}
