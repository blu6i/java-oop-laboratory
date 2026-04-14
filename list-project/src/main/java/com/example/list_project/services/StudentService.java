package com.example.list_project.services;

import com.example.list_project.entity.Student;

public interface StudentService {
    Iterable<Student> getAllStudents();

    Student getStudentById(Long id);

    Student createStudent(Student student);

    Student updateStudent(Long id, com.example.list_project.dto.student.StudentPatchRequest request);

    void deleteStudent(Long id);

    Student addSubject(Long studentId, Long subjectId);

    Student removeSubject(Long studentId, Long subjectId);

    double getGPA(Long studentId);
}
