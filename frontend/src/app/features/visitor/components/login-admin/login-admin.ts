import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../services/authSerivce/auth-service';
import { Router, RouterLink } from '@angular/router';
import { LoginRequest } from '../../../../models/login-request';

@Component({
  selector: 'app-login-admin',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './login-admin.html',
  styleUrl: './login-admin.css',
})
export class LoginAdmin {
  successMsg = '';
  errorMsg = '';

  private readonly router: Router = inject(Router);
  private readonly authService: AuthService = inject(AuthService);
  private readonly fb: FormBuilder = inject(FormBuilder);

  readonly cnxForm: FormGroup = this.fb.group({
    login: ['', Validators.required],
    password: ['', Validators.required],
  });

  onSubmit() {
    this.successMsg = '';
    this.errorMsg = '';

    const body: LoginRequest = this.cnxForm.value;

    this.authService.loginDocStaff(body).subscribe({
      next: (res) => {
        this.errorMsg = '';
        this.successMsg = res.message;

        localStorage.setItem('state', res.role);
        localStorage.setItem('id', res.id.toString());

        if (res.role === 'doctor') {
          this.router.navigate(['doc/dash']);
          return;
        }
        if (res.role === 'staff') {
          this.router.navigate(['staff/dash']);
          return;
        }

        // Rôle inattendu: fallback
        this.router.navigate(['public/home']);
      },
      error: (err) => {
        this.successMsg = '';
        const body = err.error;
        this.errorMsg =
          typeof body === 'string' ? body : body?.message ?? 'Une erreur est survenue.';
      },
    });
  }
}
