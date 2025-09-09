# Configuration des Paiements pour Docare

## Vue d'ensemble

Ce projet utilise une architecture modulaire pour les paiements, permettant d'intégrer facilement différents fournisseurs de paiement (Stripe, PayPal, etc.).

## Structure actuelle

### Entité Payment
- `paymentProviderId` : ID unique du paiement chez le fournisseur
- `paymentProvider` : Nom du fournisseur (ex: "stripe", "paypal")
- `amount` : Montant en centimes
- `currency` : Devise (ex: "mad", "eur")
- `status` : Statut du paiement
- `rendezVous` : Rendez-vous associé
- `patient` : Patient qui effectue le paiement

### Services
- `PaymentService` : Service principal pour gérer les paiements
- Interface générique pour différents fournisseurs

## Intégration d'un nouveau fournisseur de paiement

### 1. Créer un service de paiement

```typescript
// src/app/services/payment-provider.service.ts
export interface PaymentProviderService {
  createPayment(amount: number, currency: string): Promise<any>;
  confirmPayment(paymentId: string): Promise<any>;
  cancelPayment(paymentId: string): Promise<any>;
}

export class NewPaymentProviderService implements PaymentProviderService {
  // Implémentation des méthodes
}
```

### 2. Mettre à jour le composant de formulaire

```typescript
// Dans payment-form.component.ts
import { NewPaymentProviderService } from '../../services/payment-provider.service';

// Remplacer la logique de paiement
async processPayment(paymentData: any): Promise<void> {
  const paymentProvider = new NewPaymentProviderService();
  const result = await paymentProvider.createPayment(
    paymentData.amount,
    paymentData.currency
  );
  // Traitement du résultat
}
```

### 3. Configuration backend

```java
// Dans application.properties
payment.provider=new-provider
payment.provider.api.key=your-api-key
payment.provider.secret=your-secret-key
```

## Exemples d'APIs populaires

### PayPal
- Documentation : https://developer.paypal.com/
- SDK : @paypal/checkout-server-sdk

### Square
- Documentation : https://developer.squareup.com/
- SDK : square

### Razorpay
- Documentation : https://razorpay.com/docs/
- SDK : razorpay

## Tests

### Données de test
- **Carte de test** : 4242 4242 4242 4242
- **Date d'expiration** : 12/25
- **CVC** : 123

### Scénarios
1. Paiement réussi
2. Paiement refusé
3. Paiement nécessitant une authentification

## Sécurité

- Ne stockez jamais les informations de carte
- Utilisez HTTPS en production
- Validez toutes les entrées utilisateur
- Implémentez la gestion des erreurs

## Support

Pour plus d'informations sur l'intégration d'un nouveau fournisseur de paiement, consultez la documentation officielle du fournisseur choisi.
