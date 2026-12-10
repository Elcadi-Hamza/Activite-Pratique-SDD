import { Component, OnInit, inject, signal } from '@angular/core';
import Keycloak, { KeycloakProfile } from 'keycloak-js';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css',
})
export class App implements OnInit {
  private keycloak = inject(Keycloak);

  profile = signal<KeycloakProfile | undefined>(undefined);
  isAdmin = signal(false);

  async ngOnInit() {
    if (this.keycloak.authenticated) {
      this.isAdmin.set(this.keycloak.hasRealmRole('ADMIN'));
      try {
        this.profile.set(await this.keycloak.loadUserProfile());
      } catch (err) {
        console.error('Failed to load Keycloak profile', err);
      }
    }
  }

  handleLogin() {
    return this.keycloak.login({ redirectUri: window.location.origin });
  }

  handleLogout() {
    return this.keycloak.logout({ redirectUri: window.location.origin });
  }
}
