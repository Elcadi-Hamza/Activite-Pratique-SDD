import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { Products } from './ui/products/products';
import { Customers } from './ui/customers/customers';
import { Forbidden } from './ui/forbidden/forbidden';
import { authGuard } from './guards/auth-guard';
import {Orders} from './ui/orders/orders';
import {OrderDetails} from './ui/order-details/order-details';

const routes: Routes = [
  {
    path: 'products',
    component: Products,
    canActivate: [authGuard],
    data: { roles: ['ADMIN'] }
  },
  {
    path: 'customers',
    component: Customers,
    canActivate: [authGuard],
    data: { roles: ['USER'] }
  },
  {
    path: 'orders',
    component: Orders,
    canActivate: [authGuard],
    data: { roles: ['USER'] }
  },
  {
    path: 'order-details/:id',
    component: OrderDetails,
    canActivate: [authGuard],
    data: { roles: ['USER'] }
  },
  { path: 'forbidden', component: Forbidden }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
