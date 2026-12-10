import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  selector: 'app-orders',
  standalone: false,
  templateUrl: './orders.html',
  styleUrl: './orders.css',
})
export class Orders implements OnInit {
  private http = inject(HttpClient);
  private router = inject(Router);
  orders = signal<any[]>([]);

  ngOnInit() {
    this.http.get<any[]>('http://localhost:8088/api/orders').subscribe({
      next: orders => this.orders.set(orders),
      error: err => console.error(err),
    });
  }

  protected getOrderDetails(o: any) {
    this.router.navigateByUrl('/order-details/' + o.id);
  }
}
