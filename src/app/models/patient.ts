import { User } from "./user";

export interface Patient extends User {
  dateNaissance: string;
  sexe: string;
  adresse: string;
}