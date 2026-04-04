import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionProfilDoc } from './gestion-profil-doc';

describe('GestionProfilDoc', () => {
  let component: GestionProfilDoc;
  let fixture: ComponentFixture<GestionProfilDoc>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GestionProfilDoc]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionProfilDoc);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
