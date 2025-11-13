import { Component, OnInit } from '@angular/core';
import {TaskService} from '../../services/task';
import { Task } from '../../models/task.model';
import { CommonModule } from '@angular/common';
import {FormsModule, ReactiveFormsModule} from '@angular/forms'; // <-- for *ngFor



@Component({
  selector: 'app-task-list',
  imports: [CommonModule, ReactiveFormsModule, FormsModule],
  templateUrl: './task-list.html',
  styleUrl: './task-list.css',
  standalone : true
})
export class TaskList implements OnInit {

  tasks: Task[] = [];

  constructor(private taskService: TaskService) {}

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks() {
    this.taskService.getAll().subscribe({
      next: (data: any) => {
        console.log('Received:', data);
        this.tasks = data.content || []; // ✅ use 'content' from RespondDTO
      },
      error: (err) => console.error(err)
    });
  }


  deleteTask(id: number | undefined) {
    if (id && confirm('Are you sure you want to delete this task?')) {
      this.taskService.delete(id).subscribe({
        next: () => this.loadTasks(),
        error: (err) => console.error(err)
      });
    }
  }
}

