package com.rakesh.todo_list.service.Impl;

import com.rakesh.todo_list.dto.request.TaskRequest;
import com.rakesh.todo_list.dto.response.PagedResponse;
import com.rakesh.todo_list.dto.response.TaskResponse;
import com.rakesh.todo_list.exception.ResourceNotFoundException;
import com.rakesh.todo_list.model.Task;
import com.rakesh.todo_list.model.User;
import com.rakesh.todo_list.repository.TaskRepository;
import com.rakesh.todo_list.repository.UserRepository;
import com.rakesh.todo_list.service.TodoService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class TodoServiceImpl implements TodoService {

    private UserRepository userRepository;
    private TaskRepository taskRepository;

    public TodoServiceImpl(UserRepository userRepository, TaskRepository taskRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }
    @Override
    public TaskResponse createTask(String userEmail, TaskRequest taskRequest) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(
                ()-> new ResourceNotFoundException("No user found")
        );

        Task task = Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .user(user)
                .build();

        taskRepository.save(task);

        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription());
    }

    @Override
    public TaskResponse updateTask(String userEmail, Long taskId, TaskRequest taskRequest) {
        Task task = taskRepository.findById(taskId).orElseThrow(
                () -> new ResourceNotFoundException("No task found")
        );

        if (!task.getUser().getEmail().equals(userEmail)){
            throw new RuntimeException("Forbidden");
        }

        task.setTitle(taskRequest.getTitle());
        if(taskRequest.getDescription() != null){
            task.setDescription(taskRequest.getDescription());
        }
        taskRepository.save(task);

        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription());
    }

    @Override
    public void deleteTask(String userEmail, Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(
                () -> new ResourceNotFoundException("No task found")
        );

        if (!task.getUser().getEmail().equals(userEmail)){
            throw new RuntimeException("Forbidden");
        }

        taskRepository.delete(task);
    }

    @Override
    public TaskResponse getTaskById(String userEmail, Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(
                () -> new ResourceNotFoundException("No task found")
        );
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription());
    }

    @Override
    public PagedResponse<TaskResponse> getTasks(String userEmail, int page, int limit) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(
                () -> new ResourceNotFoundException("No user found")
        );

        var pageable = PageRequest.of(page - 1, limit);
        var pageResult = taskRepository.findByUserId(user.getId(), pageable);

        var tasks = pageResult.getContent().stream()
                .map(t -> new TaskResponse(t.getId(), t.getTitle(), t.getDescription()))
                .toList();

        return new PagedResponse<>(tasks, page, limit, pageResult.getTotalElements());
    }
}
