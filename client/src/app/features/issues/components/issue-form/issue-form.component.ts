import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { IssueService } from '../../services/issue.service';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastService } from '../../../../core/toast.service';
import { HttpEventType } from '@angular/common/http';

@Component({
  selector: 'app-issue-form',
  templateUrl: './issue-form.component.html'
})
export class IssueFormComponent implements OnInit {
  form: FormGroup;
  id?: number;
  files: File[] = [];
  fileProgress: { [key: number]: { percent: number } } = {};
  isSubmitting = false;

  constructor(
    private fb: FormBuilder,
    private issueService: IssueService,
    private route: ActivatedRoute,
    private router: Router,
    private toast: ToastService
  ) {
    this.form = this.fb.group({
      title: ['', Validators.required],
      description: [''],
      status: ['OPEN'],
      priority: ['MEDIUM']
    });
  }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.id = +params['id'];
        this.load(this.id);
      }
    });
  }

  load(id: number): void {
    this.issueService.get(id).subscribe({
      next: (issue: any) => {
        this.form.patchValue({
          title: issue.title,
          description: issue.description,
          status: issue.status || 'OPEN',
          priority: issue.priority || 'MEDIUM'
        });
      },
      error: (err) => {
        this.toast.error('Failed to load issue');
        setTimeout(() => this.router.navigate(['/']), 2000);
      }
    });
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.toast.error('Please fill in all required fields');
      return;
    }

    this.isSubmitting = true;
    const payload = this.form.value;

    if (this.id) {
      this.issueService.update(this.id, payload).subscribe({
        next: () => {
          this.toast.success('✅ Issue updated successfully');
          this.uploadAndReturn();
        },
        error: (err) => {
          this.isSubmitting = false;
          this.toast.error('❌ Failed to update issue');
        }
      });
    } else {
      this.issueService.create(payload).subscribe({
        next: (res: any) => {
          this.id = res.id;
          this.toast.success('✅ Issue created successfully');
          this.uploadAndReturn();
        },
        error: (err) => {
          this.isSubmitting = false;
          this.toast.error('❌ Failed to create issue');
        }
      });
    }
  }

  onFiles(event: any): void {
    this.files = Array.from(event.target.files);
  }

  removeFile(index: number): void {
    this.files.splice(index, 1);
    const newProgress: { [key: number]: { percent: number } } = {};
    this.files.forEach((_, idx) => {
      if (this.fileProgress[idx]) {
        newProgress[idx - (idx > index ? 1 : 0)] = this.fileProgress[idx];
      }
    });
    this.fileProgress = newProgress;
  }

  private async uploadAndReturn(): Promise<void> {
    if (!this.files || this.files.length === 0) {
      this.isSubmitting = false;
      this.router.navigate(['/']);
      return;
    }

    this.fileProgress = {};
    this.files.forEach((_, idx) => {
      this.fileProgress[idx] = { percent: 0 };
    });

    let successCount = 0;
    let failCount = 0;

    try {
      for (let i = 0; i < this.files.length; i++) {
        const file = this.files[i];
        await new Promise<void>((resolve, reject) => {
          this.issueService.uploadAttachment(this.id!, file).subscribe({
            next: (event: any) => {
              if (event.type === HttpEventType.UploadProgress) {
                const total = event.total ?? 0;
                const percent = total > 0 ? Math.round(100 * (event.loaded / total)) : 0;
                this.fileProgress[i].percent = percent;
              } else if (event.type === HttpEventType.Response) {
                this.fileProgress[i].percent = 100;
                successCount++;
                resolve();
              }
            },
            error: (err: any) => {
              failCount++;
              this.fileProgress[i].percent = 0;
              this.toast.error(`Upload failed: ${file.name}`);
              resolve(); // Continue with next file
            }
          });
        });
      }

      if (successCount > 0) {
        this.toast.success(`✅ ${successCount} attachment${successCount > 1 ? 's' : ''} uploaded`);
      }
      this.isSubmitting = false;
      setTimeout(() => this.router.navigate(['/']), 1500);
    } catch (error) {
      this.isSubmitting = false;
      this.toast.error('Error uploading attachments');
    }
  }
}
