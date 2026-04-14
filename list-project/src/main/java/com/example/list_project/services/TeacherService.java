package com.example.list_project.services;

import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;
import com.example.list_project.entity.Teacher;

public interface TeacherService {
    Iterable<Teacher> getAllTeachers();
    Teacher getTeacherById(Long id);
    Teacher createTeacher(Teacher teacher);
    Teacher updateTeacher(Long id, com.example.list_project.dto.teacher.TeacherPatchRequest request);
    void deleteTeacher(Long id);
    
    Teacher addSubject(Long teacherId, Long subjectId);
    Teacher removeSubject(Long teacherId, Long subjectId);
    Iterable<Project> getProjectsByStatus(Long teacherId, ProjectStatus status);
}
