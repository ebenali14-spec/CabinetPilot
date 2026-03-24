import { AbstractControl, ValidationErrors } from '@angular/forms';

export function dateNaissanceValidator(control: AbstractControl): ValidationErrors | null {
  if (!control.value) return null;
  
  const date = new Date(control.value);
  const today = new Date();
  const minDate = new Date('1900-01-01');

  if (isNaN(date.getTime())) 
    return { invalidDate: 'Date invalide' };
  
  if (date > today) 
    return { futureDate: 'La date ne peut pas être dans le futur' };
  
  if (date < minDate) 
    return { tooOld: 'Date invalide' };

  return null;
}