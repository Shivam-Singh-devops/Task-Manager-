package com.shivam.TODO_application.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String entry;
    private boolean completed=false;
    private LocalDate dueDate;
    @ManyToOne
    @JoinColumn(name = "user_id") // foreign key in task table
    private User user;
}
