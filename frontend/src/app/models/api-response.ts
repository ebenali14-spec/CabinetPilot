export interface ApiResponse {
     message:string;
      role:string;
     id:number;
}
export interface ModifyDossier{
     groupeSanguin: string;
  allergies: string[];
  antecedentsMedicaux: string[];
  maladiesChroniques: string[];
}
