import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetailsCOnsultation } from './details-consultation';

describe('DetailsCOnsultation', () => {
  let component: DetailsCOnsultation;
  let fixture: ComponentFixture<DetailsCOnsultation>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DetailsCOnsultation]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DetailsCOnsultation);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
