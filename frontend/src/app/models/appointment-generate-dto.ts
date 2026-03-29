export interface AppointmentGenerateDTO {
    idCreneau:number;
    idDoctor:number;
    idPatient:number;
}
export interface AppointmentDTO {
  id: number;
  date: string;          // Format ISO (ex: "2026-03-27T14:30:00")
  statut: string;        // ex: "CONFIRME", "ANNULE"
  nomDoctor: string;
  prenomDoctor: string;
   idPatient?:number
}
export interface modifyDossier{
    groupeSanguin: string;
  allergies: string[];
  antecedentsMedicaux: string[];
  maladiesChroniques: string[];
}
