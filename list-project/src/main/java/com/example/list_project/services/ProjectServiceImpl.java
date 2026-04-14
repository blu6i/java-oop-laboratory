package com.example.list_project.services;

import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;
import com.example.list_project.entity.Student;
import com.example.list_project.repository.ProjectRepository;
import com.example.list_project.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final StudentRepository studentRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, StudentRepository studentRepository) {
        this.projectRepository = projectRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Project getProjectById(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @Override
    @Transactional
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Project addParticipant(Long projectId, Long studentId) {
        Project project = getProjectById(projectId);
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        project.addParticipant(student);
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public Project removeParticipant(Long projectId, Long studentId) {
        Project project = getProjectById(projectId);
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        project.removeParticipant(student);
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public Project setGrade(Long projectId, Long studentId, Integer grade) {
        Project project = getProjectById(projectId);
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        project.setParticipantGrade(student, grade);
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public Project updateStatus(Long projectId, ProjectStatus status) {
        Project project = getProjectById(projectId);
        project.updateStatus(status);
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public Project updateDeadline(Long projectId, LocalDate deadline) {
        Project project = getProjectById(projectId);
        project.updateDeadline(deadline);
        return projectRepository.save(project);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getStats(Long projectId) {
        return getProjectById(projectId).getStats();
    }
}
