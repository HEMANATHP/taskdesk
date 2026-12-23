package com.taskdesk.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCommentRequest {
    public CreateCommentRequest() {
    }

    @NotBlank(message = "Should not be blank or null")
    @Size(max=500,message = "Should not exist allowed limit")
    private String message;
}
