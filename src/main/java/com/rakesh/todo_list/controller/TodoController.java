package com.rakesh.todo_list.controller;

import com.rakesh.todo_list.dto.request.TaskRequest;
import com.rakesh.todo_list.dto.response.PagedResponse;
import com.rakesh.todo_list.dto.response.TaskResponse;
import com.rakesh.todo_list.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TodoController {
    private final TodoService todoService;
    public TodoController(TodoService todoService){
        this.todoService = todoService;
    }

    private String getCurrentUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest taskRequest){
        return ResponseEntity.status(201).body(todoService.createTask(getCurrentUser(), taskRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable Long id,@Valid @RequestBody TaskRequest taskRequest){
        return ResponseEntity.ok(todoService.updateTask(getCurrentUser(), id, taskRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        todoService.deleteTask(getCurrentUser(), id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PagedResponse<TaskResponse>> list(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int limit){
        return ResponseEntity.ok(todoService.getTasks(getCurrentUser(), page, limit));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(todoService.getTaskById(getCurrentUser(), id));
    }
}
