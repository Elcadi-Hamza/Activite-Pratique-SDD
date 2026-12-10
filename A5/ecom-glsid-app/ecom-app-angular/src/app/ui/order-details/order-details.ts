import { Component, OnInit, inject, signal } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-order-details',
  standalone: false,
  templateUrl: './order-details.html',
  styleUrl: './order-details.css',
})
export class OrderDetails implements OnInit {
  private route = inject(ActivatedRoute);
  private http = inject(HttpClient);

  order = signal<any | undefined>(undefined);

  ngOnInit() {
    const orderId = this.route.snapshot.paramMap.get('id');
    this.http.get<any>(`http://localhost:8088/api/orders/${orderId}`).subscribe({
      next: order => this.order.set(order),
      error: (err: HttpErrorResponse) => console.error(err),
    });
  }

  protected getTotal(o: any): number {
    return o.productItems.reduce(
      (sum: number, pi: any) => sum + pi.price * pi.quantity, 0);
  }
}
