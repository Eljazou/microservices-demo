import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <!-- Menu de navigation -->
    <nav>
      <a routerLink="/customers" routerLinkActive="active">Clients</a>
      <a routerLink="/products" routerLinkActive="active">Produits</a>
      <a routerLink="/bills" routerLinkActive="active">Factures</a>
    </nav>

    <!-- Le composant de la route courante s'affiche ici -->
    <main>
      <router-outlet />
    </main>
  `,
})
export class App {}
