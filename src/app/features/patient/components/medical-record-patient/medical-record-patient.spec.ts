import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MedicalRecordPatient } from './medical-record-patient';

describe('MedicalRecordPatient', () => {
  let component: MedicalRecordPatient;
  let fixture: ComponentFixture<MedicalRecordPatient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MedicalRecordPatient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MedicalRecordPatient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
