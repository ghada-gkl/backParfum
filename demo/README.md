# Backend Parfum E-Commerce

API Spring Boot pour une boutique de parfums (produits, catégories, variantes, panier, commande, paiement simulé).

## Endpoints principaux
- `POST /api/auth/register` : inscription utilisateur
- `GET /api/products` : liste des produits
- `POST /api/products` : créer un produit (admin à implémenter ensuite)
- `POST /api/products/{id}/variants` : ajouter une variante
- `GET /api/categories` / `POST /api/categories`
- `GET /api/cart` : panier en cours (auth requis)
- `POST /api/cart/items` : ajouter une variante au panier
- `PUT /api/cart/items/{itemId}` / `DELETE /api/cart/items/{itemId}`
- `POST /api/orders/checkout` : transformer le panier en commande
- `POST /api/payments/order/{orderId}` : créer paiement
- `POST /api/payments/{paymentId}/paid` : marquer payé

Authentification: Basic Auth après inscription (username + mot de passe).

## Configuration MySQL
Modifier dans `application.properties`:
```
spring.datasource.username=root
spring.datasource.password=changeme
```
Créer la base:
```sql
CREATE DATABASE perfume_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Lancement
Sous Windows:
```
./mvnw.cmd spring-boot:run
```

## Prochaines améliorations
- Validation DTO (Jakarta Validation)
- Rôles ADMIN / restrictions endpoints
- Intégration paiement réel (Stripe, etc.)
- Gestion stock avancée / transactions optimistes
- Tests unitaires et d'intégration

