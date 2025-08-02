package com.sb1.example1.repostiorye;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sb1.example1.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
