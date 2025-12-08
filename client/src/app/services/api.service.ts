import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class ApiService {
  base = 'http://localhost:8080/api';
  constructor(private http: HttpClient) {}

  get(path: string, params?: any) { return this.http.get(this.base + path, { params }); }
  post(path: string, body: any) { return this.http.post(this.base + path, body); }
  put(path: string, body: any) { return this.http.put(this.base + path, body); }
  delete(path: string) { return this.http.delete(this.base + path); }
}
