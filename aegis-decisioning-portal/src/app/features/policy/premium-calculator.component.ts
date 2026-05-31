import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MockDataService } from '../../core/services/mock-data.service';
import { PremiumQuoteRequest, PremiumQuoteResponse, PolicyType } from '../../core/models/models';
import { InrPipe } from '../../shared/pipes/inr.pipe';

@Component({
  selector: 'app-premium-calculator',
  standalone: true,
  imports: [CommonModule, FormsModule, InrPipe],
  template: `
    <div>
      <div class="card" style="margin-bottom:20px;background:linear-gradient(135deg,var(--primary),var(--primary-light));color:white">
        <div class="card-body" style="display:flex;justify-content:space-between;gap:20px;align-items:center;flex-wrap:wrap">
          <div>
            <h2 style="font-size:24px;margin-bottom:8px">Smart Premium Calculator</h2>
            <p style="opacity:.86;max-width:720px">Estimate yearly premium using age, cover amount, tenure, city tier and risk factors. This is useful for customer self-service and agent-assisted selling.</p>
          </div>
          <span class="material-icons-outlined" style="font-size:56px;color:var(--accent-light)">calculate</span>
        </div>
      </div>

      <div class="grid-2">
        <div class="card">
          <div class="card-header">
            <h3>Quote Inputs</h3>
          </div>
          <div class="card-body">
            <div class="grid-2">
              <div class="form-group">
                <label>Policy Type</label>
                <select class="form-control" [(ngModel)]="request.policyType">
                  <option value="LIFE">Life</option>
                  <option value="HEALTH">Health</option>
                  <option value="TERM">Term</option>
                  <option value="VEHICLE">Vehicle</option>
                </select>
              </div>
              <div class="form-group">
                <label>Age</label>
                <input class="form-control" type="number" min="18" max="75" [(ngModel)]="request.age">
              </div>
              <div class="form-group">
                <label>Cover Amount</label>
                <input class="form-control" type="number" min="100000" step="100000" [(ngModel)]="request.coverAmount">
              </div>
              <div class="form-group">
                <label>Tenure</label>
                <select class="form-control" [(ngModel)]="request.tenure">
                  <option [ngValue]="1">1 Year</option>
                  <option [ngValue]="5">5 Years</option>
                  <option [ngValue]="10">10 Years</option>
                  <option [ngValue]="20">20 Years</option>
                  <option [ngValue]="30">30 Years</option>
                </select>
              </div>
              <div class="form-group">
                <label>City Tier</label>
                <select class="form-control" [(ngModel)]="request.cityTier">
                  <option value="TIER_1">Tier 1</option>
                  <option value="TIER_2">Tier 2</option>
                  <option value="TIER_3">Tier 3</option>
                </select>
              </div>
              <div class="form-group">
                <label>Smoker</label>
                <select class="form-control" [(ngModel)]="request.smoker">
                  <option [ngValue]="false">No</option>
                  <option [ngValue]="true">Yes</option>
                </select>
              </div>
            </div>
            <button class="btn btn-primary" style="width:100%;margin-top:8px" (click)="calculate()">
              <span class="material-icons-outlined">bolt</span> Calculate Premium
            </button>
          </div>
        </div>

        <div class="card">
          <div class="card-header">
            <h3>Quote Result</h3>
          </div>
          <div class="card-body">
            @if (quote(); as q) {
              <div class="stat-card" style="margin-bottom:14px">
                <div class="stat-icon">₹</div>
                <div class="stat-info">
                  <div class="stat-value">{{ q.finalPremium | inr }}</div>
                  <div class="stat-label">Estimated Yearly Premium</div>
                </div>
              </div>
              <div class="grid-2" style="margin-bottom:16px">
                <div class="policy-field"><span class="label">Base Premium</span><span class="value">{{ q.basePremium | inr }}</span></div>
                <div class="policy-field"><span class="label">Risk Loading</span><span class="value">{{ q.riskLoading | inr }}</span></div>
                <div class="policy-field"><span class="label">GST</span><span class="value">{{ q.gstAmount | inr }}</span></div>
                <div class="policy-field"><span class="label">Monthly Approx.</span><span class="value">{{ q.monthlyPremium | inr }}</span></div>
              </div>
              <div class="alert" [class]="q.riskBand === 'LOW' ? 'alert-success' : q.riskBand === 'MEDIUM' ? 'alert-warning' : 'alert-error'" style="margin-bottom:16px">
                Risk Band: <b>{{ q.riskBand }}</b>
              </div>
              <h4 style="font-size:13px;margin-bottom:8px;color:var(--text-secondary)">Suggestions</h4>
              @for (s of q.suggestions; track s) {
                <div style="display:flex;gap:8px;margin-bottom:8px;font-size:13px">
                  <span class="material-icons-outlined" style="font-size:16px;color:var(--success)">check_circle</span>
                  <span>{{ s }}</span>
                </div>
              }
            } @else {
              <div class="empty-state"><div class="icon">🧮</div><h3>Enter details and calculate quote</h3></div>
            }
          </div>
        </div>
      </div>
    </div>
  `
})
export class PremiumCalculatorComponent {
  request: PremiumQuoteRequest = {
    policyType: 'HEALTH' as PolicyType,
    age: 32,
    coverAmount: 1000000,
    tenure: 10,
    smoker: false,
    cityTier: 'TIER_2'
  };
  quote = signal<PremiumQuoteResponse | null>(null);

  constructor(private mockData: MockDataService) {}

  calculate() {
    this.quote.set(this.mockData.calculatePremiumQuote(this.request));
  }
}
