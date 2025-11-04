package com.sandeepnegi.youtube.LearnSpringBoot.service.impl;

import com.sandeepnegi.youtube.LearnSpringBoot.dto.AddStudentDTO;
import com.sandeepnegi.youtube.LearnSpringBoot.dto.StudentDTO;
import com.sandeepnegi.youtube.LearnSpringBoot.entity.StudentEntity;
import com.sandeepnegi.youtube.LearnSpringBoot.repository.StudentRepo;
import com.sandeepnegi.youtube.LearnSpringBoot.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
//@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepo studentRepo, ModelMapper modelMapper){
        this.studentRepo = studentRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDTO> findAll(){
        System.out.println("Get all students api ");
        List<StudentEntity> students= this.studentRepo.findAll();
//        return students.stream().map(std->modelMapper.map(std, StudentDTO.class)).toList();
        return students.stream().map(std->new StudentDTO(std.getId(), std.getName(), std.getEmail())).toList();
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        StudentEntity student = this.studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id "+id));
        return modelMapper.map(student, StudentDTO.class);
    }


    @Override
    public StudentDTO addStudent(AddStudentDTO studentDto){
        StudentEntity newStd = modelMapper.map(studentDto, StudentEntity.class);
        StudentEntity std = this.studentRepo.save(newStd);
        return modelMapper.map(std, StudentDTO.class);
    }
    @Override
    public void deleteStudentById(Long id){
        Boolean exist = this.studentRepo.existsById(id);
        if(!exist){
            throw new IllegalArgumentException("Student not found by id "+id);
        }

         studentRepo.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(Long id, AddStudentDTO studentDto){
        StudentEntity student = this.studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id "+id));

        modelMapper.map(studentDto, student);
        student = this.studentRepo.save(student);
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudentPartially(Long id, Map<String, Object> updates){
        StudentEntity student = this.studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with id "+id));

        updates.forEach((field, value)->{
            System.out.println("Field is "+field);
            switch(field){
                case "name": {
                    student.setName((String)value );
                    break;
                }
                case "email": {
                    student.setEmail((String) value);
                    break;
                }
                default:
                    throw new IllegalArgumentException("No updates found");
            }
        });

        StudentEntity updatedStudent = this.studentRepo.save(student);
        return modelMapper.map(updatedStudent, StudentDTO.class);
    }
}
