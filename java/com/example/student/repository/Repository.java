package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student.entity.Entityclass;

public interface Repository extends JpaRepository<Entityclass,Long>{

}
