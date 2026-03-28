import { TestBed } from '@angular/core/testing';

import { MedicalRecService } from './medical-rec-service';

describe('MedicalRecService', () => {
  let service: MedicalRecService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MedicalRecService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
