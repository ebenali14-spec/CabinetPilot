import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NewCreneau } from './new-creneau';

describe('NewCreneau', () => {
  let component: NewCreneau;
  let fixture: ComponentFixture<NewCreneau>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NewCreneau]
    })
    .compileComponents();

    fixture = TestBed.createComponent(NewCreneau);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
