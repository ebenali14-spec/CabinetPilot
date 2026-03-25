import { RdvDTO } from "./rdv-dto";

export interface DashboardDTO {
    nom: string;
  prenom: string;
  nombreConsultations: number;
  prochainRdv:RdvDTO

}
