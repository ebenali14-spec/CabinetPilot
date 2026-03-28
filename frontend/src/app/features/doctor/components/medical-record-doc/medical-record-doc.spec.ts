import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MedicalRecordDoc } from './medical-record-doc';

describe('MedicalRecordDoc', () => {
  let component: MedicalRecordDoc;
  let fixture: ComponentFixture<MedicalRecordDoc>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MedicalRecordDoc]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MedicalRecordDoc);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
