export interface PaymentRequest {
  rendezVousId: number;
  amount: number;
  currency: string;
  description: string;
}

export interface PaymentResponse {
  id: string;
  status: string;
  message: string;
  success: boolean;
  clientSecret?: string; // Optionnel, dépend du fournisseur
}

export interface Payment {
  id: number;
  paymentProviderId: string;
  paymentProvider: string;
  amount: number;
  currency: string;
  status: string;
  createdAt: string;
  rendezVous: Rendezvous;
  patient: Patient;
  description: string;
  failureReason?: string;
}

export interface Rendezvous {
  id: number;
  dateHeure: string;
  patient: Patient;
  medecin: Medecin;
  statut: string;
}

export interface Patient {
  id: number;
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
}

export interface Medecin {
  id: number;
  nom: string;
  prenom: string;
  specialite: string;
}

export interface PaymentFormData {
  patientName: string;
  patientEmail: string;
  cardNumber: string;
  expiryDate: string;
  cvc: string;
}

