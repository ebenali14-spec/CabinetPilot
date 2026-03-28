import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreadteMedicalRecord } from './creadte-medical-record';

describe('CreadteMedicalRecord', () => {
  let component: CreadteMedicalRecord;
  let fixture: ComponentFixture<CreadteMedicalRecord>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreadteMedicalRecord]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CreadteMedicalRecord);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
