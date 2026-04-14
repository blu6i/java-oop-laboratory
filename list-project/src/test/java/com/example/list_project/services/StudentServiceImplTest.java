package com.example.list_project.services;

import com.example.list_project.entity.Student;
import com.example.list_project.entity.Subject;
import com.example.list_project.repository.StudentRepository;
import com.example.list_project.repository.SubjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student;
    private Subject subject;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setLastName("Ivanov");
        student.setFirstName("Ivan");

        subject = new Subject();
        subject.setId(10L);
        subject.setName("Math");
    }

    @Test
    void getAllStudents_ShouldReturnList() {
        when(studentRepository.findAll()).thenReturn(Collections.singletonList(student));

        Iterable<Student> students = studentService.getAllStudents();

        assertNotNull(students);
        assertEquals(1, ((java.util.Collection<?>) students).size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void addSubject_ShouldAddSubjectAndSave() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(subjectRepository.findById(10L)).thenReturn(Optional.of(subject));
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        studentService.addSubject(1L, 10L);

        assertTrue(student.getSubjects().contains(subject));
        verify(studentRepository, times(1)).save(student);
    }

    @Test
    void getGPA_ShouldDelegateToEntity() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        // У студента нет проектов, GPA должен быть 0.0
        double gpa = studentService.getGPA(1L);

        assertEquals(0.0, gpa);
        verify(studentRepository, times(1)).findById(1L);
    }

    @Test
    void getStudentById_NotFound_ShouldThrowException() {
        when(studentRepository.findById(2L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> studentService.getStudentById(2L));

        assertEquals("Student not found", exception.getMessage());
    }
}
