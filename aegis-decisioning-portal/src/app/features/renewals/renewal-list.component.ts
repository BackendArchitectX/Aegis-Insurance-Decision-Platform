import { Component, computed, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MockDataService } from '../../core/services/mock-data.service';
import { AuthService } from '../../core/services/auth.service';
import { RenewalReminder } from '../../core/models/models';
import { InrPipe } from '../../shared/pipes/inr.pipe';

@Component({
  selector: 'app-renewal-list',
  standalone: true,
  imports: [CommonModule, InrPipe],
  template: `
    <div>
      <div class="stats-grid" style="margin-bottom:20px">
        <div class="stat-card">
          <div class="stat-icon warning">⏰</div>
          <div class="stat-info"><div class="stat-value">{{ dueSoonCount() }}</div><div class="stat-label">Due Soon</div></div>
        </div>
        <div class="stat-card">
          <div class="stat-icon error">!</div>
          <div class="stat-info"><div class="stat-value">{{ overdueCount() }}</div><div class="stat-label">Overdue</div></div>
        </div>
        <div class="stat-card">
          <div class="stat-icon success">₹</div>
          <div class="stat-info"><div class="stat-value">{{ totalDue() | inr }}</div><div class="stat-label">Total Payable</div></div>
        </div>
      </div>

      <div class="card">
        <div class="card-header">
          <div>
            <h3>Renewal Reminders</h3>
            <p style="font-size:13px;color:var(--text-muted);margin-top:4px">Track premium due dates and renewal actions to avoid policy lapse.</p>
          </div>
        </div>
        <div class="card-body" style="padding:0;overflow-x:auto">
          <table class="data-table">
            <thead>
              <tr><th>Policy</th><th>Plan</th><th>Type</th><th>Due Date</th><th>Days Left</th><th>Amount</th><th>Status</th><th>Recommended Action</th></tr>
            </thead>
            <tbody>
              @for (item of renewals(); track item.id) {
                <tr>
                  <td style="font-family:monospace;font-size:11px">{{ item.policyNumber }}</td>
                  <td style="font-weight:600">{{ item.planName }}</td>
                  <td><span class="badge-policy-type" [class]="'badge-' + item.type">{{ item.type }}</span></td>
                  <td>{{ item.dueDate }}</td>
                  <td [style.color]="item.daysLeft < 0 ? 'var(--error)' : item.daysLeft <= 30 ? 'var(--warning)' : 'var(--success)'" style="font-weight:700">
                    {{ item.daysLeft < 0 ? (-item.daysLeft + ' days overdue') : (item.daysLeft + ' days') }}
                  </td>
                  <td style="font-weight:700">{{ item.totalAmount | inr }}</td>
                  <td><span class="badge-status" [class]="statusClass(item.status)">{{ item.status.replace('_', ' ') }}</span></td>
                  <td style="max-width:320px;font-size:12px;color:var(--text-secondary)">{{ item.recommendedAction }}</td>
                </tr>
              }
            </tbody>
          </table>
        </div>
      </div>
    </div>
  `
})
export class RenewalListComponent implements OnInit {
  renewals = signal<RenewalReminder[]>([]);
  dueSoonCount = computed(() => this.renewals().filter(r => r.status === 'DUE_SOON').length);
  overdueCount = computed(() => this.renewals().filter(r => r.status === 'OVERDUE').length);
  totalDue = computed(() => this.renewals().filter(r => r.status !== 'PAID').reduce((sum, r) => sum + r.totalAmount, 0));

  constructor(private mockData: MockDataService, private authService: AuthService) {}

  ngOnInit() {
    const customerId = this.authService.user()?.id || 'CUST001';
    this.renewals.set(this.mockData.getRenewalsByCustomer(customerId));
  }

  statusClass(status: string): string {
    return status === 'OVERDUE' ? 'badge-rejected' : status === 'DUE_SOON' ? 'badge-under_review' : 'badge-active';
  }
}
