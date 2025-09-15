package com.example.LearningRESTAPI.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AddStudentRequestDTO {

    @NotBlank(message = "name is required")
    @Size(min = 3, max = 30,message = "Name shoudld have lenght 3 to 30")
    private  String name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;
}
