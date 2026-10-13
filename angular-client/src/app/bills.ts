import { DatePipe } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { ApiService } from './api.service';
import { Bill } from './models';

@Component({
  selector: 'app-bills',
  imports: [DatePipe], // pour formater la date avec | date
  template: `
    <h2>Factures</h2>

    @if (error()) {
      <p class="error">{{ error() }}</p>
    }

    <!-- Liste des factures -->
    <table>
      <thead><tr><th>ID</th><th>Date</th><th>ID client</th><th></th></tr></thead>
      <tbody>
        @for (b of bills(); track b.id) {
          <tr>
            <td>{{ b.id }}</td>
            <td>{{ b.billingDate | date: 'dd/MM/yyyy' }}</td>
            <td>{{ b.customerId }}</td>
            <td><button (click)="show(b.id)">Détails</button></td>
          </tr>
        }
      </tbody>
    </table>

    <!-- Détails de la facture sélectionnée -->
    @if (selected(); as bill) {
      <div class="card">
        <h3>Facture n° {{ bill.id }}</h3>
        <p><b>Client :</b> {{ bill.customer?.name }} ({{ bill.customer?.email }})</p>
        <table>
          <thead><tr><th>Produit</th><th>Prix unitaire</th><th>Quantité</th><th>Total</th></tr></thead>
          <tbody>
            @for (item of bill.productItems; track item.id) {
              <tr>
                <td>{{ item.product?.name }}</td>
                <td>{{ item.price }}</td>
                <td>{{ item.quantity }}</td>
                <td>{{ item.price * item.quantity }}</td>
              </tr>
            }
          </tbody>
        </table>
        <p><b>Total facture : {{ total(bill) }}</b></p>
      </div>
    }
  `,
})
export class Bills implements OnInit {
  private api = inject(ApiService);

  bills = signal<Bill[]>([]);
  selected = signal<Bill | null>(null); // facture affichée en détail
  error = signal('');

  ngOnInit() {
    this.api.getBills().subscribe({
      next: (data) => this.bills.set(data),
      error: () => this.error.set('Impossible de joindre la gateway (http://localhost:8888)'),
    });
  }

  // Charge la facture complète (client + produits récupérés via Feign côté serveur)
  show(id: number) {
    this.api.getBill(id).subscribe((bill) => this.selected.set(bill));
  }

  // Somme de prix x quantité pour toutes les lignes
  total(bill: Bill): number {
    return bill.productItems.reduce((sum, item) => sum + item.price * item.quantity, 0);
  }
}
