import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConsultationDetailsPatient } from './consultation-details-patient';

describe('ConsultationDetailsPatient', () => {
  let component: ConsultationDetailsPatient;
  let fixture: ComponentFixture<ConsultationDetailsPatient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ConsultationDetailsPatient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ConsultationDetailsPatient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
