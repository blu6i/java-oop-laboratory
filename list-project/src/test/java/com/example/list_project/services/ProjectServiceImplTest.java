package com.example.list_project.services;

import com.example.list_project.entity.Project;
import com.example.list_project.entity.Student;
import com.example.list_project.repository.ProjectRepository;
import com.example.list_project.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceImplTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private ProjectServiceImpl projectService;

    private Project project;
    private Student student;

    @BeforeEach
    void setUp() {
        project = new Project();
        project.setId(1L);
        project.setTitle("Project 1");

        student = new Student();
        student.setId(2L);
        student.setFirstName("Petr");
    }

    @Test
    void addParticipant_ShouldAddAndSave() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(studentRepository.findById(2L)).thenReturn(Optional.of(student));
        when(projectRepository.save(any(Project.class))).thenReturn(project);

        projectService.addParticipant(1L, 2L);

        assertEquals(1, project.getProjectStudents().size());
        verify(projectRepository, times(1)).save(project);
    }

    @Test
    void setGrade_ShouldUpdateEntity() {
        project.addParticipant(student);

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(studentRepository.findById(2L)).thenReturn(Optional.of(student));
        when(projectRepository.save(any(Project.class))).thenReturn(project);

        projectService.setGrade(1L, 2L, 95);

        assertEquals(95, project.getProjectStudents().get(0).getGrade());
        verify(projectRepository, times(1)).save(project);
    }

    @Test
    void getStats_ShouldReturnEntityMap() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        Map<String, Object> stats = projectService.getStats(1L);

        assertNotNull(stats);
        assertTrue(stats.containsKey("participantsCount"));
    }
}
