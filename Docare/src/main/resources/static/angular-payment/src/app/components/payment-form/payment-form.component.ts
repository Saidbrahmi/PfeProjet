import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { PaymentService } from '../../services/payment.service';
import { PaymentRequest, PaymentResponse } from '../../models/payment.model';

@Component({
  selector: 'app-payment-form',
  templateUrl: './payment-form.component.html',
  styleUrls: ['./payment-form.component.scss']
})
export class PaymentFormComponent implements OnInit {

  paymentForm: FormGroup;
  loading = false;
  errorMessage = '';
  successMessage = '';

  // Données de test (à remplacer par vos vraies données)
  consultationData = {
    type: 'Consultation générale',
    date: '15 Janvier 2024',
    doctor: 'Dr. Ahmed Benali',
    amount: 200
  };

  constructor(
    private fb: FormBuilder,
    private paymentService: PaymentService
  ) {
    this.paymentForm = this.fb.group({
      patientName: ['', [Validators.required]],
      patientEmail: ['', [Validators.required, Validators.email]],
      cardNumber: ['', [Validators.required, Validators.pattern(/^\d{16}$/)]],
      expiryDate: ['', [Validators.required, Validators.pattern(/^(0[1-9]|1[0-2])\/\d{2}$/)]],
      cvc: ['', [Validators.required, Validators.pattern(/^\d{3,4}$/)]],
      rendezVousId: [1, [Validators.required]] // À remplacer par l'ID réel du rendez-vous
    });
  }

  ngOnInit(): void {
    // Initialisation pour la nouvelle API de paiement
  }

  async onSubmit(): Promise<void> {
    if (this.paymentForm.invalid) {
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    try {
      // 1. Créer le paiement côté serveur
      const paymentRequest: PaymentRequest = {
        rendezVousId: this.paymentForm.get('rendezVousId')?.value,
        amount: this.consultationData.amount * 100, // Convertir en centimes
        currency: 'mad',
        description: `Consultation médicale - ${this.consultationData.type}`
      };

      const paymentResponse = await this.paymentService.createPayment(paymentRequest).toPromise();
      
      if (!paymentResponse?.success) {
        throw new Error(paymentResponse?.message || 'Erreur lors de la création du paiement');
      }

      // 2. Traitement du paiement avec la nouvelle API
      // TODO: Implémenter la logique de paiement avec la nouvelle API
      
      // 3. Confirmer le paiement côté serveur
      const confirmResponse = await this.paymentService.confirmPayment(
        paymentResponse.id
      ).toPromise();

      if (confirmResponse?.success) {
        this.successMessage = 'Paiement effectué avec succès !';
        this.paymentForm.reset();
        // Rediriger ou afficher un message de succès
      } else {
        throw new Error(confirmResponse?.message || 'Erreur lors de la confirmation');
      }

    } catch (error: any) {
      this.errorMessage = error.message || 'Une erreur est survenue lors du paiement';
    } finally {
      this.loading = false;
    }
  }

  // Méthode pour annuler le paiement
  async cancelPayment(paymentIntentId: string): Promise<void> {
    try {
      const response = await this.paymentService.cancelPayment(paymentIntentId).toPromise();
      if (response?.success) {
        this.successMessage = 'Paiement annulé avec succès';
      }
    } catch (error: any) {
      this.errorMessage = error.message || 'Erreur lors de l\'annulation';
    }
  }

  // Méthode pour récupérer les informations du patient depuis le localStorage ou le service d'auth
  private getCurrentPatientInfo(): any {
    // À implémenter selon votre logique d'authentification
    return {
      id: 1,
      nom: 'Patient',
      prenom: 'Test',
      email: 'patient@test.com'
    };
  }
}
