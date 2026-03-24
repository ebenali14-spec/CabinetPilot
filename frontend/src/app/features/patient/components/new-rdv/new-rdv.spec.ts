import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NewRdv } from './new-rdv';

describe('NewRdv', () => {
  let component: NewRdv;
  let fixture: ComponentFixture<NewRdv>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NewRdv]
    })
    .compileComponents();

    fixture = TestBed.createComponent(NewRdv);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
