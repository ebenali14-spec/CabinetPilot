import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LoginInternat } from './login-internat';

describe('LoginInternat', () => {
  let component: LoginInternat;
  let fixture: ComponentFixture<LoginInternat>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoginInternat]
    })
    .compileComponents();

    fixture = TestBed.createComponent(LoginInternat);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
