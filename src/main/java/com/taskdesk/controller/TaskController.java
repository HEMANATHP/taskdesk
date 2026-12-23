package com.taskdesk.controller;

import com.taskdesk.dto.CreateTaskRequest;
import com.taskdesk.dto.TaskPageResponse;
import com.taskdesk.model.Comment;
import com.taskdesk.model.Task;
import com.taskdesk.model.TaskDetails;
import com.taskdesk.repository.CommentRepository;
import com.taskdesk.service.TaskDeskUserDetails;
import com.taskdesk.service.TaskService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final ModelMapper modelMapper;
    private final TaskService taskService;
    private final CommentRepository commentRepository;

    public TaskController(ModelMapper modelMapper, TaskService taskService, CommentRepository commentRepository) {
        this.modelMapper = modelMapper;
        this.taskService = taskService;
        this.commentRepository = commentRepository;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTask();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping()
    public Task createTask (@Valid @RequestBody CreateTaskRequest request,
                            @AuthenticationPrincipal TaskDeskUserDetails principal){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(false);

        return taskService.createTask(task, principal.getId());
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody Task task){
        task.setId(id);
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

    @GetMapping("/page")
    public ResponseEntity<TaskPageResponse> getPaginatedTask(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        return ResponseEntity.ok(taskService.getTasksPaginated(page, size));
    }

    @GetMapping("/status/{completed}")
    public List<Task> getTaskBYStatus(@PathVariable boolean completed){
        return taskService.getTaskByStatus(completed);
    }

    @GetMapping("/search")
    public List<Task> getTaskByTitle(@RequestParam String title){
        return taskService.searchTaskByTitle(title);
    }

    @GetMapping("/sorted")
    public List<Task> searchTaskByStatusSortByTitle(@RequestParam boolean completed){
        return taskService.getTaskSortedByTitle(completed);
    }

    @PostMapping("/with-details")
    public  Task createTaskWithDetails(@RequestBody Task task){
        TaskDetails details = task.getTaskDetails();

        return taskService.createTaskWithDetails(task,details);
    }

    @PostMapping("/with-comments")
    public Task createTaskWithComments(@Valid @RequestBody CreateTaskRequest request){
        Task task = modelMapper.map(request,Task.class);
        return taskService.createTaskWithComments(task);
    }

    @GetMapping("/{id}/comments")
    public List<String> getTaskComments(@PathVariable Long id){
        return taskService.getCommentsByTaskId(id).stream().map(Comment::getComment).toList();
    }

}
