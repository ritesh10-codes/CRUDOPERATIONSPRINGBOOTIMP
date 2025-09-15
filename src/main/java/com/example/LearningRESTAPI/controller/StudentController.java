package com.example.LearningRESTAPI.controller;

import com.example.LearningRESTAPI.DTO.AddStudentRequestDTO;
import com.example.LearningRESTAPI.DTO.StudentDTO;
import com.example.LearningRESTAPI.entity.Student;
import com.example.LearningRESTAPI.repository.StudentRepository;
import com.example.LearningRESTAPI.service.StudentService;
import com.example.LearningRESTAPI.service.impl.StudentServiceimpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;


    @GetMapping("/student")
    public ResponseEntity<List<StudentDTO>> getStudent() {
        System.out.println("The student value is returned");
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable long id) {
        System.out.println("Student value by id is returned");
        return ResponseEntity.ok(studentService.getStudentbyid(id));
    }
// if validates then opnly go thorugh controller service
    @PostMapping("/student")
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody @Valid  AddStudentRequestDTO addStudentRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNew(addStudentRequestDTO));
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id) {
        studentService.deleteStudentbyid(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable long id, @RequestBody AddStudentRequestDTO addStudentRequestDTO) {
        return ResponseEntity.ok(studentService.updateStduent(id, addStudentRequestDTO));
    }

    @PatchMapping("/student/{id}")
    public ResponseEntity<StudentDTO> updatepartial(@PathVariable long id, @RequestBody Map<String, Objects> updates) {
        return ResponseEntity.ok(studentService.updatepartialStudent(id, updates));
    }
}
