package com.example.list_project.services;

import com.example.list_project.dto.teacher.TeacherPatchRequest;
import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;
import com.example.list_project.entity.Subject;
import com.example.list_project.entity.Teacher;
import com.example.list_project.repository.SubjectRepository;
import com.example.list_project.repository.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;
    private final UniversityService universityService;
    private final DepartamentService departamentService;

    public TeacherServiceImpl(TeacherRepository teacherRepository, 
                              SubjectRepository subjectRepository,
                              UniversityService universityService,
                              DepartamentService departamentService) {
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
        this.universityService = universityService;
        this.departamentService = departamentService;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
    }

    @Override
    @Transactional
    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    @Transactional
    public Teacher updateTeacher(Long id, TeacherPatchRequest request) {
        Teacher teacher = getTeacherById(id);
        
        if (request.getLastName() != null) teacher.setLastName(request.getLastName());
        if (request.getFirstName() != null) teacher.setFirstName(request.getFirstName());
        if (request.getMiddleName() != null) teacher.setMiddleName(request.getMiddleName());
        
        if (request.getUniversityId() != null) {
            teacher.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        }
        
        if (request.getDepartamentId() != null) {
            teacher.setDepartament(departamentService.getDepartamentById(request.getDepartamentId()));
        }
        
        if (request.getSubjectIds() != null) {
            Set<Subject> subjects = StreamSupport.stream(
                    subjectRepository.findAllById(request.getSubjectIds()).spliterator(), false)
                    .collect(Collectors.toSet());
            teacher.setSubjects(subjects);
        }
        
        return teacherRepository.save(teacher);
    }

    @Override
    @Transactional
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Teacher addSubject(Long teacherId, Long subjectId) {
        Teacher teacher = getTeacherById(teacherId);
        Subject subject = subjectRepository.findById(subjectId).orElseThrow(() -> new RuntimeException("Subject not found"));
        teacher.addSubject(subject);
        return teacherRepository.save(teacher);
    }

    @Override
    @Transactional
    public Teacher removeSubject(Long teacherId, Long subjectId) {
        Teacher teacher = getTeacherById(teacherId);
        Subject subject = subjectRepository.findById(subjectId).orElseThrow(() -> new RuntimeException("Subject not found"));
        teacher.removeSubject(subject);
        return teacherRepository.save(teacher);
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Project> getProjectsByStatus(Long teacherId, ProjectStatus status) {
        Teacher teacher = getTeacherById(teacherId);
        return teacher.getProjectsByStatus(status);
    }
}
