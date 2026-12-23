package com.taskdesk.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "task-title",nullable = false,length = 100)
    private  String title;


    @Column(length = 500)
    private String description;


    @Column(nullable = false)
    private boolean completed;

    @OneToOne(mappedBy = "task",
    cascade = CascadeType.PERSIST)
    @JsonManagedReference()
    private TaskDetails taskDetails;


    @OneToMany(mappedBy = "task",
    cascade = CascadeType.ALL,
    orphanRemoval = true)
    @JsonManagedReference("task-comments")
    private List<Comment> comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private UserEntity owner;

    public void setTaskDetails(TaskDetails taskDetails) {
        this.taskDetails = taskDetails;

        if (taskDetails != null) {
            taskDetails.setTask(this);
        }
    }

    public void addComment(Comment comment){
        comments.add(comment);
        comment.setTask(this);
    }

}
