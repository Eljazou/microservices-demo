import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';
import { Product } from './models';

@Component({
  selector: 'app-products',
  imports: [FormsModule],
  template: `
    <h2>Produits</h2>

    @if (error()) {
      <p class="error">{{ error() }}</p>
    }

    <!-- Formulaire d'ajout -->
    <form (ngSubmit)="add()" class="form">
      <input name="name" [(ngModel)]="newProduct.name" placeholder="Nom" required />
      <input name="price" type="number" [(ngModel)]="newProduct.price" placeholder="Prix" required />
      <input name="quantity" type="number" [(ngModel)]="newProduct.quantity" placeholder="Quantité" required />
      <button type="submit">Ajouter</button>
    </form>

    <!-- Tableau des produits -->
    <table>
      <thead><tr><th>ID</th><th>Nom</th><th>Prix</th><th>Quantité</th></tr></thead>
      <tbody>
        @for (p of products(); track p.id) {
          <tr><td>{{ p.id }}</td><td>{{ p.name }}</td><td>{{ p.price }}</td><td>{{ p.quantity }}</td></tr>
        }
      </tbody>
    </table>
  `,
})
export class Products implements OnInit {
  private api = inject(ApiService);

  products = signal<Product[]>([]);
  error = signal('');
  newProduct: Product = { name: '', price: 0, quantity: 0 };

  ngOnInit() {
    this.load();
  }

  load() {
    this.api.getProducts().subscribe({
      next: (data) => this.products.set(data),
      error: () => this.error.set('Impossible de joindre la gateway (http://localhost:8888)'),
    });
  }

  add() {
    this.api.addProduct(this.newProduct).subscribe(() => {
      this.newProduct = { name: '', price: 0, quantity: 0 };
      this.load();
    });
  }
}
