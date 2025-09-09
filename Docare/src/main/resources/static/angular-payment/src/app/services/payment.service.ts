import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PaymentRequest, PaymentResponse, Payment } from '../models/payment.model';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {
  private apiUrl = 'http://localhost:8081/api/payments'; // Ajustez selon votre configuration

  constructor(private http: HttpClient) { }

  // Créer un nouveau paiement
  createPayment(paymentRequest: PaymentRequest): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/create`, paymentRequest);
  }

  // Confirmer un paiement
  confirmPayment(paymentIntentId: string): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/confirm/${paymentIntentId}`, {});
  }

  // Annuler un paiement
  cancelPayment(paymentIntentId: string): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/cancel/${paymentIntentId}`, {});
  }

  // Récupérer un paiement par ID
  getPaymentById(id: number): Observable<Payment> {
    return this.http.get<Payment>(`${this.apiUrl}/${id}`);
  }

  // Récupérer un paiement par fournisseur de paiement
  getPaymentByProviderId(providerId: string): Observable<Payment> {
    return this.http.get<Payment>(`${this.apiUrl}/provider/${providerId}`);
  }

  // Récupérer les paiements d'un patient
  getPaymentsByPatient(patientId: number): Observable<Payment[]> {
    return this.http.get<Payment[]>(`${this.apiUrl}/patient/${patientId}`);
  }

  // Récupérer les paiements d'un rendez-vous
  getPaymentsByRendezVous(rendezVousId: number): Observable<Payment[]> {
    return this.http.get<Payment[]>(`${this.apiUrl}/rendez-vous/${rendezVousId}`);
  }

  // Récupérer tous les paiements
  getAllPayments(): Observable<Payment[]> {
    return this.http.get<Payment[]>(`${this.apiUrl}/all`);
  }
}

