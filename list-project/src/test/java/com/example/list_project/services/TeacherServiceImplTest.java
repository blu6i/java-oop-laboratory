package com.example.list_project.services;

import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;
import com.example.list_project.entity.Subject;
import com.example.list_project.entity.Teacher;
import com.example.list_project.repository.SubjectRepository;
import com.example.list_project.repository.TeacherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeacherServiceImplTest {

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private TeacherServiceImpl teacherService;

    private Teacher teacher;
    private Subject subject;

    @BeforeEach
    void setUp() {
        teacher = new Teacher();
        teacher.setId(1L);
        teacher.setLastName("Ivanov");
        teacher.setFirstName("Ivan");

        subject = new Subject();
        subject.setId(10L);
        subject.setName("Physics");
    }

    @Test
    void addSubject_ShouldAddSubjectAndSave() {
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));
        when(subjectRepository.findById(10L)).thenReturn(Optional.of(subject));
        when(teacherRepository.save(any(Teacher.class))).thenReturn(teacher);

        teacherService.addSubject(1L, 10L);

        assertTrue(teacher.getSubjects().contains(subject));
        verify(teacherRepository, times(1)).save(teacher);
    }

    @Test
    void getProjectsByStatus_ShouldFilterProjects() {
        Project project = new Project();
        project.setStatus(ProjectStatus.planning);
        teacher.getOwnedProjects().add(project);

        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        Iterable<Project> projects = teacherService.getProjectsByStatus(1L, ProjectStatus.planning);

        assertEquals(1, ((java.util.Collection<?>) projects).size());
    }
}
