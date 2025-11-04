package com.sandeepnegi.youtube.LearnSpringBoot.service;

import com.sandeepnegi.youtube.LearnSpringBoot.dto.AddStudentDTO;
import com.sandeepnegi.youtube.LearnSpringBoot.dto.StudentDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface StudentService {

    List<StudentDTO> findAll();

    StudentDTO getStudentById(Long id);

    StudentDTO addStudent(AddStudentDTO studentDto);

    void deleteStudentById(Long id);

    StudentDTO updateStudent(Long id, AddStudentDTO studentDTO);

    StudentDTO updateStudentPartially(Long id, Map<String, Object> student);
}
