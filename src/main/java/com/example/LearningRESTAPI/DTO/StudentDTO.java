package com.example.LearningRESTAPI.DTO;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data

public class StudentDTO {


    private  long id;
    private  String name;
    private String email;


}
