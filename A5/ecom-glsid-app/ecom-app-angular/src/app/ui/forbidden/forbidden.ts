import { Component } from '@angular/core';

@Component({
  selector: 'app-forbidden',
  standalone: false,
  template: `
    <h1>403 - Forbidden</h1>
    <p>Vous n'avez pas les autorisations nécessaires.</p>
  `
})
export class Forbidden {}
