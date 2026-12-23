package com.taskdesk.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateTaskRequest {

    public CreateTaskRequest(){
    }

    @NotBlank(message = "Title should not be empty")
    @Size(min=3,max=100,message = "Title has to be at least 3 character ")
    private String title;

    @Size(max = 500,message = "Description should not exceed 500 character")
    private String description;


    private List<@Valid CreateCommentRequest> comments;


}
