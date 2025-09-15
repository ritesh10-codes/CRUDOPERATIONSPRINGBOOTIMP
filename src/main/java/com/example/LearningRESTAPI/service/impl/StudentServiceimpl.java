package com.example.LearningRESTAPI.service.impl;

import com.example.LearningRESTAPI.DTO.AddStudentRequestDTO;
import com.example.LearningRESTAPI.DTO.StudentDTO;
import com.example.LearningRESTAPI.entity.Student;
import com.example.LearningRESTAPI.repository.StudentRepository;
import com.example.LearningRESTAPI.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor //return all constructor related to arg
public class StudentServiceimpl implements StudentService {
private  final ModelMapper modelMapper;
//final is required for required arg
    private final StudentRepository studentRepository;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        List<StudentDTO> studentDTOList=students.stream()
                .map(student ->modelMapper.map(student,StudentDTO.class))
                .toList();
        return studentDTOList;
    }

    @Override
    public StudentDTO getStudentbyid(long id) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID"+id));
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO createNew(AddStudentRequestDTO addStudentRequestDTO) {
        Student newstudent=modelMapper.map(addStudentRequestDTO,Student.class);
        Student student=studentRepository.save(newstudent);
       return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public void deleteStudentbyid(long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by id "+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDTO updateStduent(long id, AddStudentRequestDTO addStudentRequestDTO) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id"+id));
        modelMapper.map(addStudentRequestDTO,student);//update from dto to student
        student=studentRepository.save(student);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO updatepartialStudent(long id, Map<String, Objects> updates) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found for id :"+id));

        updates.forEach((field,value)->{
            switch (field){
                case "name" : student.setName(value.toString());
                case "email": student.setEmail(value.toString());
                default:throw new IllegalArgumentException("Field is not supported");
            }
        });
       Student savestudent=studentRepository.save(student);

        return  modelMapper.map(student,StudentDTO.class);
    }


}
