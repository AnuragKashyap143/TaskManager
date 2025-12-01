package com.anurag.Controller;

import com.anurag.Model.Task;
import com.anurag.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/")
    public String Home(Model model){
        model.addAttribute("tasks",taskService.getAll());
        return "index";
    }

    @GetMapping("/add-task")
    public String addTaskForm() {
        return "add-task";
    }

    @PostMapping("/save")
    public String saveTaskForm(Task task){
        task.setStatus("pending");
        taskService.saveTask(task);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable int id , Model model){
        model.addAttribute("task", taskService.getTaskById(id));
        return "update_task";
    }

    @PostMapping("/update/{id}")
    public String updateTask(Task task) {
        taskService.saveTask(task);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id){
        taskService.deleteTaskById(id);
        return "redirect:/";
    }

}
