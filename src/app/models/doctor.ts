import { User } from "./user";

export interface Doctor extends User {
  specialite: string;
  numeroOrdre: string;
}