package com.sb1.example1.servvice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb1.example1.entities.Student;
import com.sb1.example1.repostiorye.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public List<Student> getAll() {

		return studentRepository.findAll();
	}

	@Override
	public void saveStudent(Student student) {

		studentRepository.save(student);
	}

}
