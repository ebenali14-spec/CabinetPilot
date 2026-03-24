import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DashStaff } from './dash-staff';

describe('DashStaff', () => {
  let component: DashStaff;
  let fixture: ComponentFixture<DashStaff>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DashStaff]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DashStaff);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
