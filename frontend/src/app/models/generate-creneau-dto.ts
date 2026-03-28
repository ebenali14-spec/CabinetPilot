export interface GenerateCreneauDTO {
    doctorId: number;
    jour: string;        // ex: "2025-04-15"
    heureDebut: string;  // ex: "09:00"
    heureFin: string;    // ex: "13:00"
    duree: number;       // en minutes
    pause: number;       // en minutes
}
