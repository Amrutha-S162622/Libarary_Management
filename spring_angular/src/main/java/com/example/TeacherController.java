package com.example;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins="http://localhost:4200")
public class TeacherController {
	
	@Autowired
    private  TeacherRepository repo;

   
	@GetMapping
    public List<Teacher> getAll() {
        return repo.findAll();
    }

   
    @PostMapping
    public Teacher addStudent(@RequestBody Teacher teacher) {
       return repo.save(teacher);
    }

  
    @PutMapping("/{id}")
    public Teacher updateStudent(@PathVariable Long id, @RequestBody Teacher teacher) {
        teacher.setId(id);
        return repo.save(teacher);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        
    }
}