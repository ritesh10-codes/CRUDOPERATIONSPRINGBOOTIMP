package com.example.LearningRESTAPI.service;


import com.example.LearningRESTAPI.DTO.AddStudentRequestDTO;
import com.example.LearningRESTAPI.DTO.StudentDTO;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService {

    public List<StudentDTO> getAllStudents();
    public StudentDTO getStudentbyid(long id);
    StudentDTO createNew(AddStudentRequestDTO addStudentRequestDTO);

    void deleteStudentbyid(long id);

    StudentDTO updateStduent(long id, AddStudentRequestDTO addStudentRequestDTO);

    StudentDTO updatepartialStudent(long id, Map<String, Objects> updates);
}
