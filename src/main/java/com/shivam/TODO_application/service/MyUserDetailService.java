package com.shivam.TODO_application.service;

import com.shivam.TODO_application.model.User;
import com.shivam.TODO_application.model.UserPrinciple;
import com.shivam.TODO_application.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=repo.findByUsername(username);
        if (user== null){
            System.out.println("404 not found");
            throw new UsernameNotFoundException("404 not found");
        }
        return new UserPrinciple(user);
    }
}
