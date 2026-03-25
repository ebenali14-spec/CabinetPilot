import { TestBed } from '@angular/core/testing';

import { DashboardServiceAllUsers } from './dashboard-service-all-users';

describe('DashboardServiceAllUsers', () => {
  let service: DashboardServiceAllUsers;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DashboardServiceAllUsers);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
