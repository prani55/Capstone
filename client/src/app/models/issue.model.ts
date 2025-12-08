export interface Attachment {
  id?: number;
  filename: string;
  contentType?: string;
  size?: number;
}

export interface Issue {
  id?: number;
  title: string;
  description?: string;
  status?: string;
  priority?: string;
  createdAt?: string;
  updatedAt?: string;
  attachments?: Attachment[];
}
