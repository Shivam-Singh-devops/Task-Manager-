package com.shivam.TODO_application.controller;

import com.shivam.TODO_application.model.User;
import com.shivam.TODO_application.model.UserPrinciple;
import com.shivam.TODO_application.model.task;
import com.shivam.TODO_application.repo.TaskRepo;
import com.shivam.TODO_application.repo.UserRepo;
import com.shivam.TODO_application.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class TaskController {
    @Autowired
    private UserRepo u;

    @Autowired
    private TaskService service;
    @GetMapping("/")
//    @AuthenticationPrincipal is a Spring Security annotation that injects the currently authenticated user into your controller methods. It makes your code cleaner, more secure, and aligned with Spring best practices.
    public String home(Model model,@AuthenticationPrincipal  UserPrinciple principle){
        System.out.println("in home");
        String username= principle.getUsername();
        User user=u.findByUsername(username);
        model.addAttribute("task",new task());
        model.addAttribute("tasks",service.findByUser(user));
        return "home";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute task t ,@AuthenticationPrincipal UserPrinciple principle ){
        String username=principle.getUsername();
        User user=u.findByUsername(username);
        t.setUser(user);
        service.save(t);
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String deleteByID(@PathVariable("id") int id){
        service.delteBYID(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    public String toggle(@PathVariable int id){
        service.toggleTaskCompletion(id);
        return "redirect:/";
    }

    @GetMapping("/register")
    public String registerpage(Model model){
        model.addAttribute("user",new User());
        return "register2";
    }
    @PostMapping("/register")
    public String registerReq(@ModelAttribute User user){
        u.save(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }
}
