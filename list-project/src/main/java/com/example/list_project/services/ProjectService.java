package com.example.list_project.services;

import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;

import java.time.LocalDate;
import java.util.Map;

public interface ProjectService {
    Iterable<Project> getAllProjects();
    Project getProjectById(Long id);
    Project createProject(Project project);
    void deleteProject(Long id);
    
    Project addParticipant(Long projectId, Long studentId);
    Project removeParticipant(Long projectId, Long studentId);
    Project setGrade(Long projectId, Long studentId, Integer grade);
    
    Project updateStatus(Long projectId, ProjectStatus status);
    Project updateDeadline(Long projectId, LocalDate deadline);
    
    Map<String, Object> getStats(Long projectId);
}
