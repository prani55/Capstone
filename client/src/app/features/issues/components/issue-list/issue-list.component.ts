import { Component, OnInit } from '@angular/core';
import { IssueService } from '../../services/issue.service';
import { ToastService } from '../../../../core/toast.service';

@Component({
  selector: 'app-issue-list',
  templateUrl: './issue-list.component.html'
})
export class IssueListComponent implements OnInit {
  issues: any[] = [];
  q = '';
  currentPage = 0;
  pageSize = 10;
  isLoadingMore = false;

  constructor(private issueService: IssueService, private toast: ToastService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.currentPage = 0;
    this.issueService.list(this.q, '', '', 0, this.pageSize).subscribe({
      next: (res: any) => {
        this.issues = res.content || res;
      },
      error: (err) => {
        this.toast.error('❌ Failed to load issues');
      }
    });
  }

  loadMore(): void {
    this.isLoadingMore = true;
    this.currentPage += 1;
    this.issueService.list(this.q, '', '', this.currentPage, this.pageSize).subscribe({
      next: (res: any) => {
        const newIssues = res.content || res;
        this.issues = [...this.issues, ...newIssues];
        this.isLoadingMore = false;
      },
      error: (err) => {
        this.isLoadingMore = false;
        this.toast.error('❌ Failed to load more issues');
      }
    });
  }

  refresh(): void {
    this.load();
    this.toast.success('✅ Issues refreshed');
  }

  clearSearch(): void {
    this.q = '';
    this.load();
  }

  deleteIssue(id: number, title: string): void {
    if (confirm(`Are you sure you want to delete "${title}"? This action cannot be undone.`)) {
      this.issueService.delete(id).subscribe({
        next: () => {
          this.load();
          this.toast.success('✅ Issue deleted successfully');
        },
        error: (err) => {
          this.toast.error('❌ Failed to delete issue');
        }
      });
    }
  }

  getStatusIcon(status: string): string {
    const icons: { [key: string]: string } = {
      'OPEN': '🔵',
      'IN_PROGRESS': '🟡',
      'CLOSED': '🟢'
    };
    return icons[status] || '⚪';
  }

  getStatusClass(status: string): string {
    const classes: { [key: string]: string } = {
      'OPEN': 'chip-open',
      'IN_PROGRESS': 'chip-in-progress',
      'CLOSED': 'chip-closed'
    };
    return classes[status] || '';
  }

  getPriorityIcon(priority: string): string {
    const icons: { [key: string]: string } = {
      'LOW': '📗',
      'MEDIUM': '📙',
      'HIGH': '📕'
    };
    return icons[priority] || '';
  }

  getPriorityClass(priority: string): string {
    const classes: { [key: string]: string } = {
      'LOW': 'chip-low',
      'MEDIUM': 'chip-medium',
      'HIGH': 'chip-high'
    };
    return classes[priority] || '';
  }
}
