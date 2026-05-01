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
  isError = false;
  loading = false;

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  onLogin() {
    this.loading = true;

    this.auth.login(this.userEmail, this.userPassword).subscribe({
      next: (response) => {
        this.loading = false;
        this.message = response.message;
        this.isError = false;

        if (response.token) {
          this.auth.saveToken(response.token);
          this.router.navigate(['/book']);
        }
      },
      error: () => {
        this.loading = false;
        this.message = 'Login failed';
        this.isError = true;
      }
    });
  }
}
