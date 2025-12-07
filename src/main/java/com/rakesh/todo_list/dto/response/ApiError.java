package com.rakesh.todo_list.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.Map;

@Getter
@AllArgsConstructor
public class ApiError {
    private String message;
    private Map<String, String> errors;
    private Instant timestamps;
}
