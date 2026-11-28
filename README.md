# Micro-services Spring Boot / Spring Cloud

Java 17 - Maven - Spring Boot 3.3.5 - Spring Cloud 2023.0.3

## Architecture

| Module              | Port | Rôle                                                       |
|---------------------|------|------------------------------------------------------------|
| `config-service`    | 9999 | Configuration centralisée (Spring Cloud Config Server)     |
| `discovery-service` | 8761 | Annuaire Eureka                                            |
| `customer-service`  | 8081 | Gestion des clients (H2)                                   |
| `inventory-service` | 8082 | Gestion des produits (H2)                                  |
| `billing-service`   | 8083 | Facturation, appelle les 2 services précédents (OpenFeign) |
| `gateway-service`   | 8888 | Spring Cloud Gateway : point d'entrée unique               |

Un client **Angular** (`angular-client`, port 4200) consomme les services en passant uniquement par la gateway.

## Captures d'écran

### Client Angular : liste des clients
Ajout d'un client par formulaire et affichage de la liste (via `customer-service`).

![Clients](docs/screenshots/angular-clients.png)

### Client Angular : liste des produits
Produits gérés par `inventory-service`.

![Produits](docs/screenshots/angular-produits.png)

### Client Angular : détails d'une facture
`billing-service` récupère le client et les produits avec OpenFeign, puis le client calcule le total.

![Factures](docs/screenshots/angular-factures.png)

### Annuaire Eureka
Les micro-services enregistrés dans `discovery-service` (http://localhost:8761).

![Eureka](docs/screenshots/eureka.png)

## Client Angular

```bash
cd angular-client
npm install
npm start        # http://localhost:4200
```

La gateway doit être lancée (en mode `dynamic` par défaut). Les URLs utilisées sont dans
`angular-client/src/app/config.ts`.

## Ouvrir dans IntelliJ

`File > Open` puis sélectionner le fichier **`pom.xml` à la racine** > "Open as Project".
Les 6 modules apparaissent ; Maven télécharge les dépendances.
Lombok : activer `Settings > Build > Compiler > Annotation Processors > Enable annotation processing`
(et le plugin Lombok, inclus par défaut dans IntelliJ récent).

## Ordre de démarrage (lancer chaque `*Application`)

1. `config-service`
2. `discovery-service`  -> http://localhost:8761
3. `customer-service`, `inventory-service`
4. `billing-service`
5. `gateway-service`

## Tests

Directement sur les services :

- http://localhost:8081/customers , http://localhost:8081/customers/1
- http://localhost:8082/products , http://localhost:8082/products/1
- http://localhost:8083/bills/1  (facture + client + produits, récupérés via Feign)
- http://localhost:8081/customers/config  (valeurs venant du Config Service)
- http://localhost:9999/customer-service/default  (ce que le Config Service expose)

Via la gateway :

| Mode (`spring.profiles.active` dans `gateway-service/.../application.yml`) | URLs |
|---|---|
| `static` (routes écrites dans `application-static.yml`)  | `http://localhost:8888/customers`, `/products`, `/bills/1` |
| `dynamic` (routes créées depuis Eureka, par défaut)      | `http://localhost:8888/customer-service/customers`, `/inventory-service/products`, `/billing-service/bills/1` |

Ajouter un client :

```bash
curl -X POST http://localhost:8081/customers -H "Content-Type: application/json" -d "{\"name\":\"Sara\",\"email\":\"sara@gmail.com\"}"
```
