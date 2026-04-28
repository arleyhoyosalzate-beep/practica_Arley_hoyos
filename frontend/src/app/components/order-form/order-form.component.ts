import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { OrderService } from '../../services/order.service';

@Component({
  selector: 'app-order-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './order-form.component.html',
  styleUrl: './order-form.component.css'
})
export class OrderFormComponent {
  successMessage = '';
  errorMessage = '';
  saving = false;

  readonly form = this.formBuilder.group({
    productId: [1, [Validators.required, Validators.min(1)]],
    quantity: [1, [Validators.required, Validators.min(1)]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly orderService: OrderService
  ) {}

  submit(): void {
    this.successMessage = '';
    this.errorMessage = '';

    if (this.form.invalid) {
      this.errorMessage = 'Complete the product id and quantity before creating the order.';
      return;
    }

    this.saving = true;
    const value = this.form.getRawValue();

    this.orderService.createOrder({
      items: [
        {
          productId: Number(value.productId),
          quantity: Number(value.quantity)
        }
      ]
    }).subscribe({
      next: (order) => {
        this.successMessage = `Order #${order.id} created with total ${order.total}`;
        this.saving = false;
        this.form.reset({ productId: 1, quantity: 1 }); //limpia el formulario y lo deja con los valores por defecto, para que el usuario pueda crear otra orden fácilmente si lo desea
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage = error.error?.message ?? 'Could not create order';
        this.saving = false;
      }
    });
  }
}
