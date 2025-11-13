import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Task } from '../models/task.model';


@Injectable({
  providedIn: 'root'
})
export class TaskService {
  private baseUrl = 'http://localhost:8080/api/todos';

  constructor(private http: HttpClient) {}

  // Create
  create(task: Task): Observable<any> {
    return this.http.post(`${this.baseUrl}/createTodo`, task);
  }

  // Read all (no pagination)
  getAll(): Observable<Task[]> {
    return this.http.get<Task[]>(`${this.baseUrl}/getAllTodos`);
  }

  // Read single
  getById(id: number): Observable<Task> {
    return this.http.get<Task>(`${this.baseUrl}/${id}`);
  }

  // Update
  update(id: number, task: Task): Observable<any> {
    return this.http.put(`${this.baseUrl}/updateTodo/${id}`, task);
  }

  // Delete
  delete(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/deleteTodo/${id}`);
  }
}
