package com.example.list_project.controller;

import com.example.list_project.dto.teacher.*;
import com.example.list_project.entity.Subject;
import com.example.list_project.entity.Teacher;
import com.example.list_project.services.DepartamentService;
import com.example.list_project.services.SubjectService;
import com.example.list_project.services.TeacherService;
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
 * Контроллер для работы с преподавателями.
 * Позволяет управлять штатом преподавателей и закрепленными за ними дисциплинами.
 */
@RestController
@RequestMapping("/teachers")
@Tag(name = "Преподаватели", description = "Управление преподавательским составом")
public class TeacherController {

    private final TeacherService teacherService;
    private final UniversityService universityService;
    private final DepartamentService departamentService;
    private final SubjectService subjectService;

    public TeacherController(TeacherService teacherService, 
                             UniversityService universityService, 
                             DepartamentService departamentService,
                             SubjectService subjectService) {
        this.teacherService = teacherService;
        this.universityService = universityService;
        this.departamentService = departamentService;
        this.subjectService = subjectService;
    }

    /**
     * Получить список всех преподавателей.
     * @return Перечень преподавателей в формате Response DTO
     */
    @GetMapping
    @Operation(summary = "Получить всех преподавателей", description = "Возвращает список всех преподавателей с указанием их вузов и кафедр")
    public Iterable<TeacherResponse> getAll() {
        return StreamSupport.stream(teacherService.getAllTeachers().spliterator(), false)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получить полную анкету преподавателя по его ID.
     * @param id Уникальный идентификатор преподавателя
     * @return Объект с данными преподавателя
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали преподавателя", description = "Возвращает полную информацию о преподавателе и списке его предметов")
    public TeacherResponse getById(
            @Parameter(description = "ID преподавателя") @PathVariable Long id) {
        return toResponse(teacherService.getTeacherById(id));
    }

    /**
     * Получение списка дисциплин, которые ведет преподаватель.
     * @param id Уникальный идентификатор преподавателя
     * @return Множество названий предметов
     */
    @GetMapping("/{id}/subjects")
    @Operation(summary = "Получить предметы преподавателя", description = "Возвращает список названий всех дисциплин, закрепленных за преподавателем")
    public Set<String> getSubjects(
            @Parameter(description = "ID преподавателя") @PathVariable Long id) {
        return teacherService.getTeacherById(id).getSubjects().stream()
                .map(Subject::getName)
                .collect(Collectors.toSet());
    }

    /**
     * Точечное добавление предмета преподавателю.
     * @param id ID преподавателя
     * @param subjectId ID предмета
     * @return Обновленная анкету преподавателя
     */
    @PostMapping("/{id}/subjects/{subjectId}")
    @Operation(summary = "Добавить предмет преподавателю", description = "Закрепляет новую учебную дисциплину за преподавателем")
    public TeacherResponse addSubject(
            @Parameter(description = "ID преподавателя") @PathVariable Long id,
            @Parameter(description = "ID предмета") @PathVariable Long subjectId) {
        return toResponse(teacherService.addSubject(id, subjectId));
    }

    /**
     * Точечное удаление предмета у преподавателя.
     * @param id ID преподавателя
     * @param subjectId ID предмета
     */
    @DeleteMapping("/{id}/subjects/{subjectId}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить предмет у преподавателя", description = "Отвязывает учебную дисциплину от преподавателя")
    public void removeSubject(
            @Parameter(description = "ID преподавателя") @PathVariable Long id,
            @Parameter(description = "ID предмета") @PathVariable Long subjectId) {
        teacherService.removeSubject(id, subjectId);
    }

    /**
     * Регистрация нового преподавателя.
     * @param request Данные для создания (ФИО, вуз, кафедра, предметы)
     * @return Созданный объект преподавателя
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать преподавателя", description = "Добавляет нового преподавателя в систему и привязывает его к кафедре")
    public TeacherResponse create(@Valid @RequestBody TeacherCreateRequest request) {
        Teacher teacher = new Teacher();
        teacher.setLastName(request.getLastName());
        teacher.setFirstName(request.getFirstName());
        teacher.setMiddleName(request.getMiddleName());
        teacher.setUniversity(universityService.getUniversityById(request.getUniversityId()));
        teacher.setDepartament(departamentService.getDepartamentById(request.getDepartamentId()));
        
        if (request.getSubjectIds() != null && !request.getSubjectIds().isEmpty()) {
            Set<Subject> subjects = StreamSupport.stream(
                    subjectService.getSubjectsByIds(request.getSubjectIds()).spliterator(), false)
                    .collect(Collectors.toSet());
            teacher.setSubjects(subjects);
        }
        
        return toResponse(teacherService.createTeacher(teacher));
    }

    /**
     * Частичное обновление данных преподавателя.
     * @param id ID преподавателя
     * @param request Обновляемые поля
     * @return Обновленный объект преподавателя
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить преподавателя", description = "Обновляет личные данные, кафедру или список предметов преподавателя")
    public TeacherResponse update(
            @Parameter(description = "ID преподавателя") @PathVariable Long id, 
            @Valid @RequestBody TeacherPatchRequest request) {
        return toResponse(teacherService.updateTeacher(id, request));
    }

    /**
     * Удаление преподавателя из системы.
     * @param id ID преподавателя
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить преподавателя", description = "Удаляет запись о преподавателе из системы")
    public void delete(
            @Parameter(description = "ID преподавателя") @PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }

    /**
     * Вспомогательный метод маппинга сущности Teacher в DTO ответа.
     */
    private TeacherResponse toResponse(Teacher t) {
        return new TeacherResponse(
                t.getId(),
                t.getLastName(),
                t.getFirstName(),
                t.getMiddleName(),
                t.getUniversity().getName(),
                t.getDepartament().getName(),
                t.getAddedAt(),
                t.getSubjects().stream().map(Subject::getName).collect(Collectors.toSet())
        );
    }
}
