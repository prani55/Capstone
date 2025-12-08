import { Component } from '@angular/core';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-toast',
  template: `
    <div class="toast-wrap" aria-live="polite">
      <div *ngFor="let t of toast.toasts" class="toast" [ngClass]="t.type">
        {{ t.message }}
        <button class="toast-close" (click)="toast.dismiss(t.id)" aria-label="Dismiss notification">×</button>
      </div>
    </div>
  `
})
export class ToastComponent {
  constructor(public toast: ToastService) {}
}
