import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RdvDetailsPatient } from './rdv-details-patient';

describe('RdvDetailsPatient', () => {
  let component: RdvDetailsPatient;
  let fixture: ComponentFixture<RdvDetailsPatient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RdvDetailsPatient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RdvDetailsPatient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
