import { Component, OnInit, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-products',
  standalone: false,
  templateUrl: './products.html',
  styleUrl: './products.css',
})
export class Products implements OnInit {
  private http = inject(HttpClient);
  products = signal<any[]>([]);

  ngOnInit() {
    this.http.get<any[]>('http://localhost:8087/api/products').subscribe({
      next: data => this.products.set(data),
      error: err => console.error(err),
    });
  }
}
