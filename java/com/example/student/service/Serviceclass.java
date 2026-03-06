package com.example.student.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.entity.Entityclass;
import com.example.student.repository.Repository;


@Service
public class Serviceclass {

	@Autowired
    private Repository studentRepository;

    
    public Serviceclass(Repository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Entityclass> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Entityclass> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Entityclass createuser(Entityclass student) {
        return studentRepository.save(student);
    }

   
    public Entityclass updatestudent(Long id, Entityclass student) {

        Entityclass existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(student.getName());
        existing.setCollege(student.getCollege());
        existing.setRoll(student.getRoll());
        existing.setQualification(student.getQualification());
        existing.setCourse(student.getCourse());
        existing.setYear(student.getYear());
        existing.setCertificate(student.getCertificate());
        existing.setHallTicketNo(student.getHallTicketNo());

        return studentRepository.save(existing);
    }

    public void deletestudent(Long id) {
        studentRepository.deleteById(id);
    }
}
