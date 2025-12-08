import { Injectable } from '@angular/core';

export interface Toast {
  id: number;
  message: string;
  type?: 'success' | 'error' | 'info';
}

@Injectable({ providedIn: 'root' })
export class ToastService {
  toasts: Toast[] = [];

  show(message: string, type: Toast['type'] = 'info', duration = 3500) {
    const id = Date.now() + Math.floor(Math.random() * 1000);
    const t: Toast = { id, message, type };
    this.toasts.push(t);
    setTimeout(() => this.dismiss(id), duration);
  }

  success(message: string, duration = 3500) { this.show(message, 'success', duration); }
  error(message: string, duration = 4000) { this.show(message, 'error', duration); }

  dismiss(id: number) { this.toasts = this.toasts.filter(t => t.id !== id); }
  clear() { this.toasts = []; }
}
