import { User } from "./user";

export interface Doctor extends User {
  specialite: string;
  numeroOrdre: string;
  
  adresse: string ;
  description: string ;
  idCabinet: number;
  telephoneCabinet: string 
}
// models/note.model.ts
export interface Note {
  id?:number;
  contenu: string;
}

// models/diagnostic.model.ts
export interface Diagnostic {
  id?:number;
  description: string;
  code: string;
}

// models/ordonnance.model.ts
export interface Ordonnance {
  id?:number;
  medicaments: string[];
}

// models/traitement.model.ts
export interface Traitement {
  id?:number;
  description: string;
  dateDebut: string;
  dateFin: string;
  statut: string;
}

// models/consultation.model.ts


export interface CreateConsultation {
  motif: string;
  appointmentId: number;
  dossierId?: number;
  doctorId?: number;
  notes: string[];
  diagnostics: Diagnostic[];
  ordonnances: Ordonnance[];
  traitements: Traitement[];
}
export interface Consultation {
  idConsultation: number;
  date: string; // ou Date si tu convertis
  motif: string;

  diagnostics: Diagnostic[];
  notes: Note[];
  ordonnances: Ordonnance[];
  traitements: Traitement[];
}
export interface PlanningItemDTO {
  date: string | Date;
  fullName: string;
  statut: 'CONFIRME' | 'ANNULE' | 'EFFECTUE'; // Ajustez selon vos énumérations
}

export interface DashDoc {
  nom: string;
  prenom: string;
  totalConsultationsAujourdhui: number;
  totalPatientsAvecRdv: number;
  planningDuJour: PlanningItemDTO[];
  totStaff:number;
}
