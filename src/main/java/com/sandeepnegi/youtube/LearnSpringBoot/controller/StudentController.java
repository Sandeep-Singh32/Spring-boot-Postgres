package com.sandeepnegi.youtube.LearnSpringBoot.controller;

import com.sandeepnegi.youtube.LearnSpringBoot.dto.AddStudentDTO;
import com.sandeepnegi.youtube.LearnSpringBoot.dto.StudentDTO;
import com.sandeepnegi.youtube.LearnSpringBoot.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    //If RequiredArgsConstructor is written then we dont have to write constructor for DI
    //    public StudentController(StudentServiceImpl studentService){
    //        this.studentService = studentService;
    //    }



    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents(){
//        return ResponseEntity.status(HttpStatus.OK).body(this.studentService.findAll());
        return ResponseEntity.ok(this.studentService.findAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudent(@PathVariable("id") Long studentId){
//        return this.studentService.getStudentById(studentId);
        return ResponseEntity.ok(this.studentService.getStudentById(studentId));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(@RequestBody @Valid AddStudentDTO studentDTO){
         return ResponseEntity.status(HttpStatus.CREATED).body(this.studentService.addStudent(studentDTO));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable() Long id){
//        return ResponseEntity.ok(null);
        this.studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @RequestBody  AddStudentDTO student){
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentPartially(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(studentService.updateStudentPartially(id, updates));
    }
}
