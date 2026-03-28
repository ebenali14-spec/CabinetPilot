import { AbstractControl, ValidationErrors, ValidatorFn } from '@angular/forms';

export function creneauDateValidator(): ValidatorFn {
  return (control: AbstractControl): ValidationErrors | null => {
    if (!control.value) return null;

    const selectedDate = new Date(control.value);
    const today = new Date();
    today.setHours(0, 0, 0, 0);

    const maxDate = new Date();
    maxDate.setHours(0, 0, 0, 0);
    maxDate.setMonth(maxDate.getMonth() + 3); // Ajoute exactement 3 mois

    if (isNaN(selectedDate.getTime())) {
      return { invalidDate: true };
    }

    if (selectedDate < today) {
      return { pastDate: 'La date ne peut pas être passée' };
    }

    if (selectedDate > maxDate) {
      return { tooFar: 'La date ne peut pas dépasser 3 mois dans le futur' };
    }

    return null;
  };
}