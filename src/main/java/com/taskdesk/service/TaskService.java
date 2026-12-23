package com.taskdesk.service;

import com.taskdesk.model.Comment;
import com.taskdesk.model.Task;
import com.taskdesk.model.TaskDetails;
import com.taskdesk.model.UserEntity;
import com.taskdesk.repository.CommentRepository;
import com.taskdesk.repository.TaskRepository;
import com.taskdesk.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.taskdesk.dto.TaskPageResponse;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, CommentRepository commentRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
    }

    public List<Task> getAllTask(){
        return taskRepository.findAll();
    }

    public Task createTask(Task task, Long userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setOwner(user);

        return taskRepository.save(task);
    }

    public Optional<Task> getTaskById(Long id){
        return taskRepository.findById(id);
    }

    public  void deleteTask(Long id){
         taskRepository.deleteById(id);
    }

    public TaskPageResponse getTasksPaginated(int page, int size) {

        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException(
                    "Page must be non-negative and size must be positive"
            );
        }

        Pageable pageable = PageRequest.of(page, size , Sort.by("title").ascending());

        Page<Task> taskPage = taskRepository.findAll(pageable);

        return new TaskPageResponse(
                taskPage.getContent(),
                taskPage.getNumber(),
                taskPage.getSize(),
                taskPage.getTotalElements(),
                taskPage.getTotalPages(),
                taskPage.hasNext()
        );
    }

    public List<Task> getTaskByStatus(boolean completed){
        return taskRepository.findByCompleted(false);
    }

    public List<Task> searchTaskByTitle(String title){
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Task> getTaskSortedByTitle(boolean completed){
        return taskRepository.findByCompletedOrderByTitleAsc(completed);
    }

    public Task createTaskWithDetails(Task task, TaskDetails details){
        task.setTaskDetails(details);
        return taskRepository.save(task);
    }

    public Task createTaskWithComments(Task task){
       if(task.getComments() != null){
           for(Comment comment:task.getComments()){
               comment.setTask(task);
           }
       }
       return taskRepository.save(task);
    }

    public List<Comment> getCommentsByTaskId(Long taskId) {
        return commentRepository.findByTask_Id(taskId);
    }

    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(existingTask);
    }
}
