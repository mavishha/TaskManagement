import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Task } from './task';

@Injectable({
  providedIn: 'root'
})
export class TaskService {
    private getTaskurl="http://localhost:8081/task/getTask";
    private addTaskurl="http://localhost:8081/task/addtask";
    private gettaskbyid="http://localhost:8081/task/getOne/{id}";
    private edittaskurl="http://localhost:8081/task/edit/{id}";
    private removeTaskurl="http://localhost:8081/task/delete/{id}";
    constructor(private http:HttpClient) {}

    fetchTaskData(){
       return this.http.get<Task[]>(this.getTaskurl);
    }
    addTaskData(task:Task){
      return this.http.post(this.addTaskurl,task);
    }
    getTaskbyId(id:number){     
      const url=this.gettaskbyid.replace("{id}",id.toString());
      return this.http.get<Task>(url);
    }

    editById(id:number,task:Task){
      const url=this.edittaskurl.replace("{id}",id.toString());
      return this.http.put<Task>(url,task);
    }

    removeById(id:number){
      const url=this.removeTaskurl.replace("{id}",id.toString());
      return this.http.delete<Task>(url);
    }
   
}
