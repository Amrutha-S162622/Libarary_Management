package com.example;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins="http://localhost:4200")
public class StudentController {
	
	@Autowired
    private  StudentRepository repo;



    @GetMapping
    public List<Student> getAll() {
        return repo.findAll();
    }

   
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
       return repo.save(student);
    }

  
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        student.setId(id);
        return repo.save(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        
    }
}