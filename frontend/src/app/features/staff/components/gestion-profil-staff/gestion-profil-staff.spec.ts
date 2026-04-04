import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionProfilStaff } from './gestion-profil-staff';

describe('GestionProfilStaff', () => {
  let component: GestionProfilStaff;
  let fixture: ComponentFixture<GestionProfilStaff>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GestionProfilStaff]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionProfilStaff);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
