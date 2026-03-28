import { ConsultationDTO } from "./creneau-dto";

export interface MedicalRec {
  idDossier: number;
  nom: string;
  prenom: string;
  sexe: string;
  dateNaissance: string; // Reçu sous forme de string "YYYY-MM-DD" par le JSON
  email: string;
  telephone: string;
  adresse: string;
  groupeSanguin: string;
  dateCreation: string;
  
  // Listes d'informations médicales
  allergies: string[];
  antecedentsMedicaux: string[];
  maladiesChroniques: string[];
  
  // Liste des consultations (à typer plus précisément plus tard)
  consultations: ConsultationDTO[]; 
}   

export interface CreateDossierDTO {
  groupeSanguin: string;
  allergies: string[];
  antecedentsMedicaux: string[];
  maladiesChroniques: string[];}
