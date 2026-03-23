import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Task } from '../task';
import { TaskService } from '../task.service';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-edit-task',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './edit-task.component.html',
  styleUrl: './edit-task.component.css'
})
export class EditTaskComponent {
  task:Task={
    title:'',
    description:'',
    status:'',
    duedate:''
  }
  id?:number;
  constructor(private ser:TaskService,private route:ActivatedRoute,private router:Router){
    this.getTask();
  }
  onsubmit(){
    this.editTask();
  }

  getTask(){
    this.id=this.route.snapshot.params['id']; //informations in this route
    if(this.id){
      this.ser.getTaskbyId(this.id).subscribe({
        next:
        result=>{
        console.log("the id of the task is :",this.id);
        this.task=result;
        },
        error:
        error=>{
          console.log("this id is not found");
        }
      }
    )
      
    }
    
  }

   editTask(){
    this.id=this.route.snapshot.params['id']; //informations in this route
    if(this.id){
      this.ser.editById(this.id,this.task).subscribe(result=>{
        console.log("the id of the task is :",this.id);
        // this.task=result;
        this.router.navigate(['/task']);
      })
      
    }
    
  }

}
