import { FormGroup } from "@angular/forms";

export class FormHelper {
    static isInvalid(form:FormGroup,field:string){
        const control=form.get(field)
        return !!(control && control.invalid && control.touched)
    }
    static getError(form:FormGroup,field:string):string{
        const control=form.get(field)
        if(!control|| !control.errors) return ""

    if (control.errors['required']) return 'Ce champ est obligatoire';
    if (control.errors['email']) return 'Email invalide';
    if (control.errors['minlength']) return `Minimum ${control.errors['minlength'].requiredLength} caractères`;
    if (control.errors['invalidDate']) return control.errors['invalidDate'];
    if (control.errors['futureDate']) return control.errors['futureDate'];
    if (control.errors['tooOld']) return control.errors['tooOld'];
    if(control.errors["pattern"] && field=="telephone" ) return "Le numéro de téléphone doit contenir uniquement des chiffres (8 chiffres)"
    // Nouveaux blocs pour le creneauDateValidator
if (control.errors['pastDate']) {
    return control.errors['pastDate'];
}

if (control.errors['tooFar']) {
    return control.errors['tooFar'];
}

if (control.errors['invalidDate']) {
    // Si c'est un booléen true, on renvoie un message par défaut, sinon la chaîne
    return typeof control.errors['invalidDate'] === 'string' 
        ? control.errors['invalidDate'] 
        : 'Date invalide';
}

    return 'Champ invalide';

    }
}
