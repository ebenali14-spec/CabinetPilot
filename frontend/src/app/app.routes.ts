import { Routes } from '@angular/router';
import { DoctorLayout } from './features/doctor/doctor-layout/doctor-layout';
import { PatientLayout } from './features/patient/components/patient-layout/patient-layout';
import { StaffLayout } from './features/staff/components/staff-layout/staff-layout';
import { PublicLayout } from './features/visitor/components/public-layout/public-layout';
import { SignIn } from './features/visitor/components/sign-in/sign-in';
import { DashboardPatient } from './features/patient/components/dashboard-patient/dashboard-patient';
import { MedicalRecordPatient } from './features/patient/components/medical-record-patient/medical-record-patient';
import { DashboardDoc } from './features/doctor/components/dashboard-doc/dashboard-doc';
import { Agenda } from './features/sharedMedicals/components/agenda/agenda';
import { PatientList } from './features/doctor/components/patient-list/patient-list';
import { RdvList } from './features/doctor/components/rdv-list/rdv-list';
import { Availability } from './features/staff/components/availability/availability';
import { PatientDetails } from './features/sharedMedicals/components/patient-details/patient-details';
import { ConsultationDetails } from './features/sharedMedicals/components/consultation-details/consultation-details';
import { RdvListPatient } from './features/patient/components/rdv-list-patient/rdv-list-patient';
import { NewRdv } from './features/patient/components/new-rdv/new-rdv';
import { RdvDetailsPatient } from './features/patient/components/rdv-details-patient/rdv-details-patient';
import { Home } from './features/visitor/components/home/home';
import { Login } from './features/visitor/components/login/login';
import { ConsultationAdd } from './features/doctor/components/consultation-add/consultation-add';
import { ConsultationDetailsPatient } from './features/patient/components/consultation-details-patient/consultation-details-patient';
import { Error404 } from './features/sharedAll/components/error404/error404';
import { DashStaff } from './features/staff/components/dash-staff/dash-staff';
import { LoginAdmin } from './features/visitor/components/login-admin/login-admin';
import { GestionProfil } from './features/sharedAll/components/gestion-profil/gestion-profil';
import { authGuard } from './auth-guard';
import { StaffList } from './features/doctor/components/staff-list/staff-list';
import { StaffAdd } from './features/doctor/components/staff-add/staff-add';
import { StaffDetails } from './features/doctor/components/staff-details/staff-details';
import { NewCreneau } from './features/staff/components/new-creneau/new-creneau';
import { MedicalRecordDoc } from './features/doctor/components/medical-record-doc/medical-record-doc';
import { CreadteMedicalRecord } from './features/doctor/components/creadte-medical-record/creadte-medical-record';

export const routes: Routes = [
    {path:"doc",component:DoctorLayout,canActivate:[authGuard],children:[        
        {path:"dash",title:"Dashboard",component:DashboardDoc},
        {path:"profil",title:"Parametres profil",component:GestionProfil},
        {path:"staff",title:"Votre staff",component:StaffList},
        {path:"staff/add",title:"Votre staff",component:StaffAdd},
        {path:"staff/:id",title:"Détails staff",component:StaffDetails},
        {path:"agenda",title:"Agenda",component:Agenda},
        {path:"patients",title:"Patients",component:PatientList},
        {path:"patients/:id",title:"Détails Patient",component:PatientDetails}
        
           

        ,

        {path:"Rdvs",title:"Rendez-vous",component:RdvList},
        {path:"medicalRec/new/:idPatient",title:"creation dossier",component:CreadteMedicalRecord},
        {path:"medicalRec/:idPatient",title:'Dossier Medical',component:MedicalRecordDoc},
        {path: "medicalRec/consultations/new/patient/:idPatient/rdv/:idRdv", title: "Nouvelle consultation", component: ConsultationAdd},
        {path:"medicalRec/consultations/:cid",title:"Détail consultation",component:ConsultationDetails},
        
        { path: '', redirectTo: 'dash',pathMatch:"full" }
]},


    {path:"staff",component:StaffLayout,canActivate:[authGuard],children:[
        {path:"dash",title:"Dashboard",component:DashStaff},
        {path:"profil",title:"Parametres profil",component:GestionProfil},
           {path:"agenda",title:"Agenda",component:Agenda},
        {path:"patients",title:"Patients",component:PatientList},
        {path:"patients/:id",title:"Détails Patient",component:PatientDetails},
        {path:"Rdvs",title:"Rendez-vous",component:RdvList},
        {path:"medicalRec/new/:idPatient",title:"creation dossier",component:CreadteMedicalRecord},
        {path:"medicalRec/:idPatient",title:'Dossier Medical',component:MedicalRecordDoc},
        {path: "medicalRec/consultations/new/patient/:idPatient/rdv/:idRdv", title: "Nouvelle consultation", component: ConsultationAdd},
        {path:"medicalRec/consultations/:cid",title:"Détail consultation",component:ConsultationDetails},
        
        {path:"availability",title:"Crénaux",component:Availability},
        {path:"availability/new",title:"nouveau creneau",component:NewCreneau},

        { path: '', redirectTo: 'dash',pathMatch:"full" }
    ]},


        {path:"patient",component:PatientLayout,canActivate:[authGuard],children:[
        {path:"dash",title:"Dashboard",component:DashboardPatient},
        {path:"medicalRec",title:"Dossier médical",component:MedicalRecordPatient},
        { path: "medicalRec/consultations/:cid", component: ConsultationDetailsPatient },
        {path:"rdvs",title:"Vos rendez-vous",component:RdvListPatient},
            {path:"rdvs/newRdv",title:"Nouveau rdv",component:NewRdv},
        {path:"rdvs/:rid",title:"Details rdv",component:RdvDetailsPatient},
        {path:"profil",title:"Parametres profil",component:GestionProfil},
        { path: '', redirectTo: 'dash',pathMatch:"full" }


    ]},


    {path:"public",component:PublicLayout,children:[
        {path:"signIn",title:"inscription",component:SignIn},
        { path: 'loginPatients', title: 'Connexion', component: Login},
        { path: 'loginAdmin', title: 'Connexion Admin', component: LoginAdmin},
         {path:"home",title:"Accueil",component:Home},
         { path: '', redirectTo:'home',pathMatch:"full"}
        
    ]},
    { path: '', redirectTo: 'public/home', pathMatch: 'full' },
    { path: '**',title:"404",component:Error404 }
];
 