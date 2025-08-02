package com.sb1.example1.servvice;

import java.util.List;

import com.sb1.example1.entities.Student;

public interface StudentService {

	public List<Student> getAll();

	public void saveStudent(Student student);

}
