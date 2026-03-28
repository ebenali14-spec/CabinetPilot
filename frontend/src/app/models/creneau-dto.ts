export interface CreneauDTO {
    doctorId: number;
    jour: string;        // Format ISO: "yyyy-MM-dd"
    heureDebut: string;  // Format ISO: "HH:mm:ss" ou "HH:mm"
    heureFin: string;    // Format ISO: "HH:mm:ss" ou "HH:mm"
    duree: number;
    idDTO:number;
    disponible:boolean;
}

