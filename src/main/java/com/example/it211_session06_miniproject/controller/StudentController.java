package com.example.it211_session06_miniproject.controller;

import com.example.it211_session06_miniproject.model.entity.Student;
import com.example.it211_session06_miniproject.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentRepository studentRepository;

    @GetMapping
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public  Student findById(@PathVariable Long id) {
        return studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }

    @PostMapping
    public Student insertStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        student.setId(id);
        return studentRepository.save(student);
    }

    @PatchMapping("/{id}")
    public Student patchStudent(@PathVariable Long id,@RequestBody Student student){
        Student existing=studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        if(student.getFullName()!=null){
            existing.setFullName(student.getFullName());
        }
        if(student.getEmail()!=null){
            existing.setEmail(student.getEmail());
        }
        if (student.getGpa()!=null){
            existing.setGpa(student.getGpa());
        }
        return  studentRepository.save(existing);
    }
    @DeleteMapping("{id}")
    public void deleteStudent(@PathVariable Long id){
        studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        studentRepository.deleteById(id);
    }
}
