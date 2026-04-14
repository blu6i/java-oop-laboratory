package com.example.list_project.controller;

import com.example.list_project.dto.student.*;
import com.example.list_project.entity.Student;
import com.example.list_project.entity.Subject;
import com.example.list_project.services.GroupService;
import com.example.list_project.services.StudentService;
import com.example.list_project.services.SubjectService;
import com.example.list_project.services.UniversityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Контроллер для работы со студентами.
 * Обеспечивает управление данными студентов, профилями и академическими показателями.
 */
@RestController
@RequestMapping("/students")
@Tag(name = "Студенты", description = "Управление студентами и их успехами")
public class StudentController {

    private final StudentService studentService;
    private final UniversityService universityService;
    private final GroupService groupService;
    private final SubjectService subjectService;

    public StudentController(StudentService studentService, 
                             UniversityService universityService, 
                             GroupService groupService,
                             SubjectService subjectService) {
        this.studentService = studentService;
        this.universityService = universityService;
        this.groupService = groupService;
        this.subjectService = subjectService;
    }

    /**
     * Получение списка всех студентов.
     * @return Перечень студентов в формате Response DTO
     */
    @GetMapping
    @Operation(summary = "Получить список всех студентов", description = "Возвращает список всех студентов с их вузами и группами")
    public Iterable<StudentResponse> getAll() {
        return StreamSupport.stream(studentService.getAllStudents().spliterator(), false)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получение полной анкеты студента по его ID.
     * @param id Уникальный идентификатор студента
     * @return Объект с полными данными студента
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали студента", description = "Возвращает полную информацию о студенте, включая список предметов")
    public StudentResponse getById(
            @Parameter(description = "ID студента") @PathVariable Long id) {
        return toResponse(studentService.getStudentById(id));
    }

    /**
     * Получение списка предметов, закрепленных за студентом.
     * @param id Уникальный идентификатор студента
     * @return Множество названий дисциплин
     */
    @GetMapping("/{id}/subjects")
    @Operation(summary = "Получить предметы студента", description = "Возвращает список названий всех дисциплин, которые изучает студент")
    public Set<String> getSubjects(
            @Parameter(description = "ID студента") @PathVariable Long id) {
        return studentService.getStudentById(id).getSubjects().stream()
                .map(Subject::getName)
                .collect(Collectors.toSet());
    }

    /**
     * Точечное добавление предмета студенту.
     * @param id ID студента
     * @param subjectId ID предмета
     * @return Обновленная анкета студента
     */
    @PostMapping("/{id}/subjects/{subjectId}")
    @Operation(summary = "Добавить предмет студенту", description = "Привязывает новую учебную дисциплину к студенту")
    public StudentResponse addSubject(
            @Parameter(description = "ID студента") @PathVariable Long id,
            @Parameter(description = "ID предмета") @PathVariable Long subjectId) {
        return toResponse(studentService.addSubject(id, subjectId));
    }

    /**
     * Точечное удаление предмета у студента.
     * @param id ID студента
     * @param subjectId ID предмета
     */
    @DeleteMapping("/{id}/subjects/{subjectId}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить предмет у студента", description = "Отвязывает учебную дисциплину от студента")
    public void removeSubject(
            @Parameter(description = "ID студента") @PathVariable Long id,
            @Parameter(description = "ID предмета") @PathVariable Long subjectId) {
        studentService.removeSubject(id, subjectId);
    }

    /**
     * Расчет среднего балла (GPA) студента на основе оценок за проекты.
     * @param id Уникальный идентификатор студента
     * @return Числовое значение среднего балла
     */
    @GetMapping("/{id}/gpa")
    @Operation(summary = "Рассчитать средний балл (GPA)", description = "Рассчитывает средний балл студента на основе оценок за все его проекты")
    public double getGPA(
            @Parameter(description = "ID студента") @PathVariable Long id) {
        return studentService.getGPA(id);
    }

    /**
     * Регистрация нового студента в системе.
     * @param request Данные для создания (ФИО, вуз, группа, предметы)
     * @return Созданный объект студента
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать студента", description = "Регистрирует нового студента и привязывает его к вузу и группе")
    public StudentResponse create(@Valid @RequestBody StudentCreateRequest request) {
        Student student = new Student();
        student.setLastName(request.getLastName());
        student.setFirstName(request.getFirstName());
        student.setMiddleName(request.getMiddleName());
        student.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        student.setGroup(groupService.getGroupById(request.getGroupId()));
        
        if (request.getSubjectIds() != null && !request.getSubjectIds().isEmpty()) {
            Set<Subject> subjects = StreamSupport.stream(
                    subjectService.getSubjectsByIds(request.getSubjectIds()).spliterator(), false)
                    .collect(Collectors.toSet());
            student.setSubjects(subjects);
        }
        
        return toResponse(studentService.createStudent(student));
    }

    /**
     * Частичное обновление данных студента.
     * @param id ID студента
     * @param request Обновляемые поля
     * @return Обновленный объект студента
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить студента", description = "Обновляет личные данные, группу или список предметов студента")
    public StudentResponse update(
            @Parameter(description = "ID студента") @PathVariable Long id, 
            @Valid @RequestBody StudentPatchRequest request) {
        return toResponse(studentService.updateStudent(id, request));
    }

    /**
     * Удаление записи о студенте из системы.
     * @param id ID студента
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить студента", description = "Удаляет запись о студенте из системы")
    public void delete(
            @Parameter(description = "ID студента") @PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    /**
     * Вспомогательный метод маппинга сущности Student в DTO ответа.
     */
    private StudentResponse toResponse(Student s) {
        return new StudentResponse(
                s.getId(),
                s.getLastName(),
                s.getFirstName(),
                s.getMiddleName(),
                s.getUniversity().getName(),
                s.getGroup().getName(),
                s.getAddedAt(),
                s.getSubjects().stream().map(Subject::getName).collect(Collectors.toSet())
        );
    }
}
