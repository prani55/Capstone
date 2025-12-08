import { Component, OnInit } from '@angular/core';
import { IssueService } from '../../services/issue.service';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastService } from '../../../../core/toast.service';

@Component({
  selector: 'app-issue-detail',
  templateUrl: './issue-detail.component.html'
})
export class IssueDetailComponent implements OnInit {
  issue: any = null;
  isDeleting = false;

  constructor(
    private issueService: IssueService,
    private route: ActivatedRoute,
    private router: Router,
    private toast: ToastService
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.load(+params['id']);
      }
    });
  }

  load(id: number): void {
    this.issueService.get(id).subscribe({
      next: (issue: any) => {
        this.issue = issue;
      },
      error: (err) => {
        this.toast.error('❌ Failed to load issue');
        setTimeout(() => this.router.navigate(['/']), 2000);
      }
    });
  }

  download(attachment: any): void {
    const url = `http://localhost:8080/api/attachments/${attachment.id}/download`;
    window.open(url, '_blank');
    this.toast.success(`📥 Downloading ${attachment.filename}`);
  }

  confirmDelete(): void {
    const msg = `Are you sure you want to delete "${this.issue?.title}"? This action cannot be undone.`;
    if (confirm(msg)) {
      this.deleteIssue();
    }
  }

  private deleteIssue(): void {
    if (!this.issue?.id) return;

    this.isDeleting = true;
    this.issueService.delete(this.issue.id).subscribe({
      next: () => {
        this.toast.success('✅ Issue deleted successfully');
        setTimeout(() => this.router.navigate(['/']), 1500);
      },
      error: (err) => {
        this.isDeleting = false;
        this.toast.error('❌ Failed to delete issue');
      }
    });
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
