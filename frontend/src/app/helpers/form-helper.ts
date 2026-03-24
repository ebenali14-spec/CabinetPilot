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

    return 'Champ invalide';

    }
}
