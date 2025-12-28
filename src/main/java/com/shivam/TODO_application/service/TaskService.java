package com.shivam.TODO_application.service;

import com.shivam.TODO_application.model.User;
import com.shivam.TODO_application.model.task;
import com.shivam.TODO_application.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepo repo;

    public List<task> findAll() {
        return repo.findAll();
    }

    public void save(task t) {
        repo.save(t);
    }

    public void delteBYID(int id) {
        repo.deleteById(id);
    }
    public void toggleTaskCompletion(int id){
       Optional<task> t=repo.findById(id);
       if (t.isPresent()){
            task t1=t.get();
            t1.setCompleted(!t1.isCompleted()); //toggle
           repo.save(t1);
       }

    }
    public List<task> findByUser(User user) {
        return repo.findByUser(user);
    }



}
