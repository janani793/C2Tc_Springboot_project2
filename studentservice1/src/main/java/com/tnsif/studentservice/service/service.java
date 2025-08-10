package com.tnsif.studentservice.service;

import com.tnsif.studentservice.entity.Student;
import com.tnsif.studentservice.repository.repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class service {

    private final repository studentRepository;

    // Constructor name must match class name 'service' or use @Autowired
    public service(repository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Read All
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Read by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Update
    public Student updateStudent(Long id, Student updatedStudent) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(updatedStudent.getName());
                    student.setEmail(updatedStudent.getEmail());
                    student.setDepartment(updatedStudent.getDepartment());
                    student.setCollege(updatedStudent.getCollege());
                    student.setPlacementStatus(updatedStudent.getPlacementStatus());
                    student.setCompanyName(updatedStudent.getCompanyName());
                    student.setPackageOffered(updatedStudent.getPackageOffered());
                    return studentRepository.save(student);
                }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Delete
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}

