package com.example.student.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.entity.Entityclass;
import com.example.student.service.Serviceclass;





@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:4200")
public class Controllerclass {

	@Autowired
    private Serviceclass service;

    @GetMapping
    public List<Entityclass> all() {
        return service.getAllStudents();
    }

    @PostMapping
    public Entityclass createuser(@RequestBody Entityclass s) {
        return service.createuser(s);
    }

    @GetMapping("/{id}")
    public Optional<Entityclass> one(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Entityclass updatestudent(@PathVariable Long id, @RequestBody Entityclass s) {
        return service.updatestudent(id, s);
    }

    @DeleteMapping("/{id}")
    public void deletestudent(@PathVariable Long id) {
        service.deletestudent(id);
    }
}
