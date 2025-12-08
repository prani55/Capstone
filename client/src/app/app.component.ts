import { Component, OnInit } from '@angular/core';
import { IssueService } from './services/issue.service';

@Component({
  selector: 'app-root',
  template: `
  <div class="container">
    <div class="header">
      <h1>Issue Tracker</h1>
      <div class="header-actions">
        <button class="btn btn-ghost refresh-btn" (click)="onRefresh()">Refresh</button>
        <a routerLink="/new" class="btn btn-primary">New Issue</a>
      </div>
    </div>
    <router-outlet></router-outlet>
  </div>
  <app-toast></app-toast>
  `
})
export class AppComponent implements OnInit {
  issueCount = 0;
  constructor(private issueService: IssueService) {}

  ngOnInit(): void {
    this.loadCount();
  }

  loadCount(): void {
    this.issueService.list('').subscribe({
      next: (res: any) => {
        // API returns a pageable response; fall back to array length if needed
        this.issueCount = res?.totalElements ?? (res?.length ?? 0);
      },
      error: () => {
        this.issueCount = 0;
      }
    });
  }

  onRefresh(): void {
    // refresh the issue count and trigger a soft reload of the list if desired
    this.loadCount();
    // also trigger a full reload for compatibility
    try {
      window.location.reload();
    } catch (e) {
      location.reload();
    }
  }
}
