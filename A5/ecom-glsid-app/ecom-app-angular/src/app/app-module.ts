import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import {
  provideKeycloak,
  createInterceptorCondition,
  IncludeBearerTokenCondition,
  INCLUDE_BEARER_TOKEN_INTERCEPTOR_CONFIG,
  includeBearerTokenInterceptor,
} from 'keycloak-angular';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { Products } from './ui/products/products';
import { Customers } from './ui/customers/customers';
import { Forbidden } from './ui/forbidden/forbidden';
import { Orders } from './ui/orders/orders';
import { OrderDetails } from './ui/order-details/order-details';

const urlCondition = createInterceptorCondition<IncludeBearerTokenCondition>({
  urlPattern: /^http:\/\/localhost:(8087|8088)(\/.*)?$/i,
});

@NgModule({
  declarations: [App, Products, Customers, Forbidden, Orders, OrderDetails],
  imports: [BrowserModule, AppRoutingModule],
  providers: [
    provideKeycloak({
      config: {
        url: 'http://localhost:8080',
        realm: 'enset-realm',
        clientId: 'app-test',
      },
      initOptions: {
        onLoad: 'check-sso',
        silentCheckSsoRedirectUri: window.location.origin + '/silent-check-sso.html',
      },
    }),
    { provide: INCLUDE_BEARER_TOKEN_INTERCEPTOR_CONFIG, useValue: [urlCondition] },
    provideHttpClient(withInterceptors([includeBearerTokenInterceptor])),
  ],
  bootstrap: [App],
})
export class AppModule {}
