// Adresse de la Gateway (point d'entrée unique de tous les micro-services)
export const GATEWAY_URL = 'http://localhost:8888';

// URLs en mode de routage DYNAMIQUE de la gateway (profil "dynamic", par défaut)
export const CUSTOMERS_URL = GATEWAY_URL + '/customer-service/customers';
export const PRODUCTS_URL = GATEWAY_URL + '/inventory-service/products';
export const BILLS_URL = GATEWAY_URL + '/billing-service/bills';

// Si la gateway est en mode STATIQUE (profil "static"), remplacer par :
//   CUSTOMERS_URL = GATEWAY_URL + '/customers'
//   PRODUCTS_URL  = GATEWAY_URL + '/products'
//   BILLS_URL     = GATEWAY_URL + '/bills'
