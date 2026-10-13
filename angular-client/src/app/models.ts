// Ces interfaces décrivent le JSON renvoyé par les micro-services

export interface Customer {
  id?: number; // "?" = optionnel (pas d'id avant l'enregistrement)
  name: string;
  email: string;
}

export interface Product {
  id?: number;
  name: string;
  price: number;
  quantity: number;
}

// Une ligne de facture
export interface ProductItem {
  id: number;
  productId: number;
  quantity: number;
  price: number;
  product?: Product; // rempli par billing-service via Feign
}

export interface Bill {
  id: number;
  billingDate: string;
  customerId: number;
  customer?: Customer; // rempli par billing-service via Feign
  productItems: ProductItem[];
}
