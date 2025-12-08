import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { HttpEvent } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ApiService {
  base = environment.apiBase;
  constructor(private http: HttpClient) {}

  createIssue(issue: any) { return this.http.post<any>(`${this.base}/issues`, issue); }
  listIssues(params?: any) {
    let p = new HttpParams();
    if (params) Object.keys(params).forEach(k => { if (params[k] != null && params[k] !== '') p = p.set(k, params[k]); });
    return this.http.get<any[]>(`${this.base}/issues`, { params: p });
  }
  getIssue(id: number) { return this.http.get<any>(`${this.base}/issues/${id}`); }
  updateIssue(id: number, issue: any) { return this.http.put<any>(`${this.base}/issues/${id}`, issue); }
  deleteIssue(id: number) { return this.http.delete(`${this.base}/issues/${id}`); }

  uploadAttachments(issueId: number, formData: FormData): Observable<HttpEvent<any>> {
    return this.http.post<any[]>(`${this.base}/issues/${issueId}/attachments`, formData, { reportProgress: true, observe: 'events' as const });
  }

  uploadAttachment(issueId: number, file: File): Observable<HttpEvent<any>> {
    const fd = new FormData();
    fd.append('files', file, file.name);
    return this.http.post<any[]>(`${this.base}/issues/${issueId}/attachments`, fd, { reportProgress: true, observe: 'events' as const });
  }

  listAttachments(issueId: number) { return this.http.get<any[]>(`${this.base}/issues/${issueId}/attachments`); }
  download(url: string) { return this.http.get(url, { responseType: 'blob' }); }
}
