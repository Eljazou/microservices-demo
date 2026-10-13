import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { BILLS_URL, CUSTOMERS_URL, PRODUCTS_URL } from './config';
import { Bill, Customer, Product } from './models';

// Service unique : tous les appels HTTP vers la gateway sont ici
@Injectable({ providedIn: 'root' })
export class ApiService {
  // HttpClient envoie les requêtes HTTP
  private http = inject(HttpClient);

  // ----- Clients -----
  getCustomers(): Observable<Customer[]> {
    return this.http.get<Customer[]>(CUSTOMERS_URL);
  }

  addCustomer(customer: Customer): Observable<Customer> {
    return this.http.post<Customer>(CUSTOMERS_URL, customer);
  }

  // ----- Produits -----
  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(PRODUCTS_URL);
  }

  addProduct(product: Product): Observable<Product> {
    return this.http.post<Product>(PRODUCTS_URL, product);
  }

  // ----- Factures -----
  getBills(): Observable<Bill[]> {
    return this.http.get<Bill[]>(BILLS_URL);
  }

  // Facture complète (avec client et produits)
  getBill(id: number): Observable<Bill> {
    return this.http.get<Bill>(BILLS_URL + '/' + id);
  }
}
