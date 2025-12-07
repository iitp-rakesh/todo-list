package com.rakesh.todo_list.service;

import com.rakesh.todo_list.dto.request.TaskRequest;
import com.rakesh.todo_list.dto.response.PagedResponse;
import com.rakesh.todo_list.dto.response.TaskResponse;
import com.rakesh.todo_list.model.Task;
import org.springframework.data.domain.PageRequest;

public interface TodoService{
    TaskResponse createTask(String userEmail, TaskRequest taskRequest);
    TaskResponse updateTask(String userEmail, Long taskId, TaskRequest taskRequest);
    void deleteTask(String userEmail, Long taskId);
    TaskResponse getTaskById(String userEmail, Long taskId);
    PagedResponse<TaskResponse> getTasks(String userEmail, int page, int limit);
}
