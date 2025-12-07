package com.rakesh.todo_list.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class TaskRequest {
    @NotBlank(message = "Title is required")
    private String title;

    private String description;
}
