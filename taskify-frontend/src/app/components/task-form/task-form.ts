import { Component, EventEmitter, Output } from '@angular/core';
import { TaskService } from '../../services/task';
import { Task } from '../../models/task.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-task-form',
  imports: [CommonModule, FormsModule],
  templateUrl: './task-form.html',
  styleUrl: './task-form.css',
  standalone: true,
})
export class TaskForm {

  @Output() taskAdded = new EventEmitter<void>(); // ✅ emits event after saving

  task: Task = { title: '', description: '', completed: false };

  constructor(private taskService: TaskService) {}

  saveTask() {
    this.taskService.create(this.task).subscribe({
      next: () => {
        // alert('Task created successfully!');
        this.task = { title: '', description: '', completed: false };

        this.taskAdded.emit(); // ✅ notify parent to refresh list
      },
      error: (err) => console.error(err)
    });
  }
}
