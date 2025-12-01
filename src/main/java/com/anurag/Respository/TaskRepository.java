package com.anurag.Respository;

import com.anurag.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task , Integer> {

}
