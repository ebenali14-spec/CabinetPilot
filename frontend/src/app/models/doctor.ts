import { User } from "./user";

export interface Doctor extends User {
  specialite: string;
  numeroOrdre: string;
}
// models/note.model.ts
export interface Note {
  contenu: string;
}

// models/diagnostic.model.ts
export interface Diagnostic {
  description: string;
  code: string;
}

// models/ordonnance.model.ts
export interface Ordonnance {
  medicaments: string[];
}

// models/traitement.model.ts
export interface Traitement {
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
