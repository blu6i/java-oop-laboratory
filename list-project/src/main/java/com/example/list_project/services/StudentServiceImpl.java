package com.example.list_project.services;

import com.example.list_project.dto.student.StudentPatchRequest;
import com.example.list_project.entity.Student;
import com.example.list_project.entity.Subject;
import com.example.list_project.repository.StudentRepository;
import com.example.list_project.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final UniversityService universityService;
    private final GroupService groupService;

    public StudentServiceImpl(StudentRepository studentRepository,
            SubjectRepository subjectRepository,
            UniversityService universityService,
            GroupService groupService) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.universityService = universityService;
        this.groupService = groupService;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    @Transactional
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, StudentPatchRequest request) {
        Student student = getStudentById(id);

        if (request.getLastName() != null)
            student.setLastName(request.getLastName());
        if (request.getFirstName() != null)
            student.setFirstName(request.getFirstName());
        if (request.getMiddleName() != null)
            student.setMiddleName(request.getMiddleName());

        if (request.getUniversityId() != null) {
            student.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        }

        if (request.getGroupId() != null) {
            student.setGroup(groupService.getGroupById(request.getGroupId()));
        }

        if (request.getSubjectIds() != null) {
            Set<Subject> subjects = StreamSupport.stream(
                    subjectRepository.findAllById(request.getSubjectIds()).spliterator(), false)
                    .collect(Collectors.toSet());
            student.setSubjects(subjects);
        }

        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Student addSubject(Long studentId, Long subjectId) {
        Student student = getStudentById(studentId);
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        student.addSubject(subject);
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public Student removeSubject(Long studentId, Long subjectId) {
        Student student = getStudentById(studentId);
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        student.removeSubject(subject);
        return studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public double getGPA(Long studentId) {
        return getStudentById(studentId).calculateGPA();
    }
}
