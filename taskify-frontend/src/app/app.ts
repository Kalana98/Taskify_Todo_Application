import {Component, signal, ViewChild} from '@angular/core';
import {TaskList} from './components/task-list/task-list';
import {TaskForm} from './components/task-form/task-form';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-root',
  imports: [
    TaskList,
    TaskForm,
    FormsModule
  ],

  templateUrl: './app.html',
  styleUrl: './app.css',
  standalone : true,

})
export class App {
  protected readonly title = signal('taskify-frontend');

  @ViewChild(TaskList) taskList!: TaskList;

  onTaskAdded() {
    // ✅ refresh task list immediately
    this.taskList.loadTasks();
  }
}
