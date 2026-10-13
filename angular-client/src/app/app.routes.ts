import { Routes } from '@angular/router';
import { Bills } from './bills';
import { Customers } from './customers';
import { Products } from './products';

// Une URL du navigateur = un composant affiché
export const routes: Routes = [
  { path: 'customers', component: Customers },
  { path: 'products', component: Products },
  { path: 'bills', component: Bills },
  { path: '', redirectTo: 'customers', pathMatch: 'full' }, // page d'accueil
];
