import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Customer } from './models';

@Component({
  selector: 'app-customers',
  imports: [FormsModule], // nécessaire pour [(ngModel)]
  template: `
    <h2>Clients</h2>

    @if (error()) {
      <p class="error">{{ error() }}</p>
    }

    <!-- Formulaire d'ajout -->
    <form (ngSubmit)="add()" class="form">
      <input name="name" [(ngModel)]="newCustomer.name" placeholder="Nom" required />
      <input name="email" [(ngModel)]="newCustomer.email" placeholder="Email" required />
      <button type="submit">Ajouter</button>
    </form>

    <!-- Tableau des clients -->
    <table>
      <thead><tr><th>ID</th><th>Nom</th><th>Email</th></tr></thead>
      <tbody>
        @for (c of customers(); track c.id) {
          <tr><td>{{ c.id }}</td><td>{{ c.name }}</td><td>{{ c.email }}</td></tr>
        }
      </tbody>
    </table>
  `,
})
export class Customers implements OnInit {
  private api = inject(ApiService);

  // signal : valeur réactive, l'écran se met à jour quand elle change
  customers = signal<Customer[]>([]);
  error = signal('');
  newCustomer: Customer = { name: '', email: '' };

  // Appelé automatiquement à l'affichage du composant
  ngOnInit() {
    this.load();
  }

  load() {
    this.api.getCustomers().subscribe({
      next: (data) => this.customers.set(data),
      error: () => this.error.set('Impossible de joindre la gateway (http://localhost:8888)'),
    });
  }

  add() {
    this.api.addCustomer(this.newCustomer).subscribe(() => {
      this.newCustomer = { name: '', email: '' }; // vide le formulaire
      this.load(); // recharge la liste
    });
  }
}
