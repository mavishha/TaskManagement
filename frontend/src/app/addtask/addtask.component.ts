import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Route, Router, RouterLink } from '@angular/router';
import { Task } from '../task';
import { FormsModule } from '@angular/forms';
import { TaskService } from '../task.service';

@Component({
  selector: 'app-addtask',
  standalone: true,
  imports: [RouterLink,CommonModule,FormsModule],
  templateUrl: './addtask.component.html',
  styleUrl: './addtask.component.css'
})
export class AddtaskComponent {
task:Task={
  title:'',
  description:'',
	status:'',
	duedate:'' 
}
constructor(private ser:TaskService,private route:Router){}
addTask(){
  this.ser.addTaskData(this.task).subscribe(resu=>{
    console.log("result",resu);
    this.navigateTo();
  });
}
onsubmit(){
  this.addTask();
}
navigateTo(){
  this.route.navigate(['/task']);
}
}
