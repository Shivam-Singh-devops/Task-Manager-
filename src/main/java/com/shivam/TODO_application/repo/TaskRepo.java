package com.shivam.TODO_application.repo;

import com.shivam.TODO_application.model.User;
import com.shivam.TODO_application.model.task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<task,Integer> {
    List<task> findByUser(User user);

}
