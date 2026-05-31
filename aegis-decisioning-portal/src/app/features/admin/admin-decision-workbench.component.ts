import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-decision-workbench',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="page-header">
      <h2>Decision Workbench</h2>
      <p>Operational view for claim triage, underwriting decisions and audit traceability.</p>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <span class="material-icons-outlined stat-icon">rule</span>
        <div class="stat-value">18</div>
        <div class="stat-label">Active Rules</div>
      </div>
      <div class="stat-card">
        <span class="material-icons-outlined stat-icon">speed</span>
        <div class="stat-value">82%</div>
        <div class="stat-label">Straight-through Rate</div>
      </div>
      <div class="stat-card">
        <span class="material-icons-outlined stat-icon">manage_search</span>
        <div class="stat-value">6</div>
        <div class="stat-label">Manual Review Queue</div>
      </div>
      <div class="stat-card">
        <span class="material-icons-outlined stat-icon">assignment_turned_in</span>
        <div class="stat-value">99.8%</div>
        <div class="stat-label">Decision Availability</div>
      </div>
    </div>

    <div class="card" style="margin-top:24px">
      <div class="card-header">
        <h3>Decision Audit Trail</h3>
        <span class="badge warning">Decisioning module</span>
      </div>
      <table class="data-table">
        <thead>
          <tr>
            <th>Trace ID</th>
            <th>Entity</th>
            <th>Decision Type</th>
            <th>Risk</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <tr *ngFor="let event of events">
            <td>{{ event.traceId }}</td>
            <td>{{ event.entityReference }}</td>
            <td>{{ event.decisionType }}</td>
            <td><span class="badge" [class.danger]="event.riskBand === 'HIGH'" [class.warning]="event.riskBand === 'MEDIUM'" [class.success]="event.riskBand === 'LOW'">{{ event.riskBand }} - {{ event.riskScore }}</span></td>
            <td>{{ event.action }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class AdminDecisionWorkbenchComponent {
  events = [
    { traceId: 'TRC-AIDP-0001', entityReference: 'AIDP-CLM-2025-00001', decisionType: 'CLAIM_TRIAGE', riskBand: 'MEDIUM', riskScore: 42, action: 'MANUAL_REVIEW' },
    { traceId: 'TRC-AIDP-0002', entityReference: 'AIDP-VEH-2024-00004', decisionType: 'RENEWAL_RETENTION', riskBand: 'LOW', riskScore: 28, action: 'AUTO_RENEWAL_REMINDER' },
    { traceId: 'TRC-AIDP-0003', entityReference: 'AIDP-HEALTH-2024-00002', decisionType: 'UNDERWRITING_REVIEW', riskBand: 'HIGH', riskScore: 78, action: 'SENIOR_REVIEW' }
  ];
}
