import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { TaskListComponent } from './task-list/task-list.component';
import { AddtaskComponent } from './addtask/addtask.component';
import { EditTaskComponent } from './edit-task/edit-task.component';

export const routes: Routes = [
    {path:'home',component:HomeComponent},
    {path:'task',component:TaskListComponent},
    {path:'addtasks',component:AddtaskComponent},
    {path:'edittask/:id',component:EditTaskComponent},
    {path:'',redirectTo:'/home',pathMatch:'full'}
];
