import { Component } from '@angular/core';
import { Task } from '../task';
import { CommonModule } from '@angular/common';
import { TaskService } from '../task.service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-task-list',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './task-list.component.html',
  styleUrl: './task-list.component.css'
})
export class TaskListComponent {

  tasks:Task[]=[];

  constructor(private taskserv:TaskService,private router:Router){
    // this.tasks=[
    //   {
    //     "title":"work",
    //     "description":"diy",
    //     "status":"working",
    //     "duedate":"12/02/2026" 
    //   },{
    //     "title":"work",
    //     "description":"diy",
    //     "status":"working",
    //     "duedate":"12/02/2026" 
    //   },
    //   {
    //     "title":"work",
    //     "description":"diy",
    //     "status":"working",
    //     "duedate":"12/02/2026" 
    //   }
    // ]
    this.getTasks();
  }
    getTasks(){
      this.taskserv.fetchTaskData().subscribe(result=>(this.tasks=result));
    }

    editTask(id?:number){
      this.router.navigate(['/edittask',id]);
    }
  
    deleteTask(id?:number){
      if(id){
      this.taskserv.removeById(id).subscribe(res=>{
        console.log("successfully removed");
        this.getTasks();
      });
      }
    }
}
