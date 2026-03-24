import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RdvListPatient } from './rdv-list-patient';

describe('RdvListPatient', () => {
  let component: RdvListPatient;
  let fixture: ComponentFixture<RdvListPatient>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RdvListPatient]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RdvListPatient);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
