package com.example.demo.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Entity.StudentEntity;
import com.example.demo.Repository.StudentRepository;
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/add")
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return studentRepository.save(student);
    }

       @GetMapping("/all")
          public List<StudentEntity> getAllStudents() {
            return studentRepository.findAll();
    }
     @DeleteMapping("/delete/{id}")
       public void deleteStudent(@PathVariable Long id) {
        studentRepository.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public StudentEntity updateStudent(@PathVariable Long id, @RequestBody StudentEntity student) {
        StudentEntity existing = studentRepository.findById(id).orElse(null);

        if (existing != null) {
        	
            existing.setName(student.getName());
         existing.setMobile(student.getMobile());
         existing.setStack(student.getStack());
          existing.setJoinedOn(student.getJoinedOn());
          
            existing.setEndingOn(student.getEndingOn());
               existing.setStatus(student.getStatus());
            return studentRepository.save(existing);
        }

               return null;
    }
}