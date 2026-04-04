import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionProfilPatient } from './gestion-profil-patient';

describe('GestionProfilPatient', () => {
  let component: GestionProfilPatient;
  let fixture: ComponentFixture<GestionProfilPatient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GestionProfilPatient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionProfilPatient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
