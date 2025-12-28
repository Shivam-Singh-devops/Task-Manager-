package com.shivam.TODO_application.repo;

import com.shivam.TODO_application.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
    User findByUsername(String username);
}
