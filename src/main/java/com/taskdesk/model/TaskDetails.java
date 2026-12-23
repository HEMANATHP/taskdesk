package com.taskdesk.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.taskdesk.enums.Priority;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class TaskDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;


    private Integer estimatedHour;

    @OneToOne
    @JoinColumn(name = "task_id",unique = true)
    @JsonBackReference
    private Task task;

    public TaskDetails() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Integer getEstimatedHour() {
        return estimatedHour;
    }

    public void setEstimatedHour(Integer estimatedHour) {
        this.estimatedHour = estimatedHour;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}
