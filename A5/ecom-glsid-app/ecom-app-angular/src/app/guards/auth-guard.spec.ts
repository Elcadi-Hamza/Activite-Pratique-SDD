import { TestBed } from '@angular/core/testing';
import { provideRouter, Router, UrlTree } from '@angular/router';
import { KeycloakService } from 'keycloak-angular';

import { authGuard } from './auth-guard';

describe('authGuard', () => {
  let keycloak: jasmine.SpyObj<KeycloakService>;

  const run = (roles?: string[]) =>
    TestBed.runInInjectionContext(() =>
      authGuard({ data: { roles } } as any, { url: '/products' } as any)
    );

  beforeEach(() => {
    keycloak = jasmine.createSpyObj('KeycloakService', [
      'isLoggedIn',
      'login',
      'getUserRoles'
    ]);
    keycloak.login.and.resolveTo();

    TestBed.configureTestingModule({
      providers: [
        provideRouter([]),
        { provide: KeycloakService, useValue: keycloak }
      ]
    });
  });

  it('redirige vers le login si non authentifié', async () => {
    keycloak.isLoggedIn.and.returnValue(false);
    expect(await run(['ADMIN'])).toBeFalse();
    expect(keycloak.login).toHaveBeenCalled();
  });

  it('autorise si aucun rôle requis', async () => {
    keycloak.isLoggedIn.and.returnValue(true);
    expect(await run()).toBeTrue();
  });

  it('autorise si le rôle est présent', async () => {
    keycloak.isLoggedIn.and.returnValue(true);
    keycloak.getUserRoles.and.returnValue(['ADMIN']);
    expect(await run(['ADMIN'])).toBeTrue();
  });

  it('redirige vers /forbidden si le rôle manque', async () => {
    keycloak.isLoggedIn.and.returnValue(true);
    keycloak.getUserRoles.and.returnValue(['USER']);

    const result = await run(['ADMIN']);

    expect(result instanceof UrlTree).toBeTrue();
    expect(TestBed.inject(Router).serializeUrl(result as UrlTree)).toBe('/forbidden');
  });
});
