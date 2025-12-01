package com.anurag.Service;

import com.anurag.Model.Task;
import com.anurag.Respository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public List<Task> getAll(){
        return repo.findAll();
    }

    public void saveTask(Task task) {
        repo.save(task);
    }

    public Task getTaskById(int id) {
        return repo.findById(id).orElse(null);
    }


    public void deleteTaskById(int id) {
        repo.deleteById(id);
    }
}
