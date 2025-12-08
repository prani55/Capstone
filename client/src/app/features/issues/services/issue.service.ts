import { Injectable } from '@angular/core';
import { ApiService } from '../../../core/api.service';
import { Issue } from '../models/issue.model';

@Injectable({ providedIn: 'root' })
export class IssueService {
  constructor(private api: ApiService) {}

  list(q?: string, status?: string, priority?: string, page = 0, size = 10) {
    const params: any = { page, size };
    if (q) params.q = q;
    if (status) params.status = status;
    if (priority) params.priority = priority;
    return this.api.listIssues(params);
  }

  get(id: number) { return this.api.getIssue(id); }
  create(issue: Issue) { return this.api.createIssue(issue); }
  update(id: number, issue: Issue) { return this.api.updateIssue(id, issue); }
  delete(id: number) { return this.api.deleteIssue(id); }
  uploadAttachments(id: number, formData: FormData) { return this.api.uploadAttachments(id, formData); }
  uploadAttachment(id: number, file: File) { return this.api.uploadAttachment(id, file); }
}
