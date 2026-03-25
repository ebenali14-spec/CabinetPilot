import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';


export const authGuard: CanActivateFn = (route, state) => {
  const router:Router=inject(Router)
  const role:string=localStorage.getItem('state')?? 'visiteur'
  if(role=='visiteur'){
    router.navigate(['public/loginPatients'])
    return false;
  }
  const url=state.url
  if(url.startsWith('/doc')&& role!='doctor'){
    router.navigate(['public/home']);
    return false;  
  }
   if (url.startsWith('/staff') && role !== 'staff') {
    router.navigate(['public/home']);
    return false;
  }
   if (url.startsWith('/patient') && role !== 'patient') {
    router.navigate(['public/home']);
    return false;
  }
  return true;
};
