package com.example.list_project.controller;

import com.example.list_project.dto.project.*;
import com.example.list_project.dto.student.StudentResponse;
import com.example.list_project.entity.Project;
import com.example.list_project.entity.ProjectStatus;
import com.example.list_project.entity.ProjectStudent;
import com.example.list_project.entity.Student;
import com.example.list_project.entity.Subject;
import com.example.list_project.services.ProjectService;
import com.example.list_project.services.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Основной контроллер для управления проектами.
 * Обеспечивает жизненный цикл проекта: от планирования до завершения и оценки участников.
 */
@RestController
@RequestMapping("/projects")
@Tag(name = "Проекты", description = "Управление учебными проектами, составом команд и оценками")
public class ProjectController {

    private final ProjectService projectService;
    private final TeacherService teacherService;

    public ProjectController(ProjectService projectService, TeacherService teacherService) {
        this.projectService = projectService;
        this.teacherService = teacherService;
    }

    /**
     * Получение всех проектов в системе.
     * @return Список проектов с основной информацией
     */
    @GetMapping
    @Operation(summary = "Получить список всех проектов", description = "Возвращает краткую информацию о всех зарегистрированных проектах")
    public Iterable<ProjectResponse> getAll() {
        return StreamSupport.stream(projectService.getAllProjects().spliterator(), false)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получение детальной информации о проекте.
     * Включает статистику и полный список участников (ParticipationResponse).
     * @param id ID проекта
     * @return Детальный ответ по проекту
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали проекта", description = "Возвращает полную информацию проекта, включая статистику и список участников с их оценками")
    public ProjectResponse getById(
            @Parameter(description = "ID проекта") @PathVariable Long id) {
        Project p = projectService.getProjectById(id);
        ProjectResponse response = toResponse(p);
        response.setParticipants(p.getProjectStudents().stream()
                .map(this::toParticipationResponse)
                .collect(java.util.stream.Collectors.toList()));
        return response;
    }

    /**
     * Получение списка участников в формате Participation (с оценками).
     * @param id ID проекта
     * @return Список участников с баллами
     */
    @GetMapping("/{id}/participants")
    @Operation(summary = "Получить список участников (с оценками)", description = "Возвращает список участников проекта с ФИО, группой и текущей оценкой")
    public Iterable<ParticipationResponse> getParticipants(
            @Parameter(description = "ID проекта") @PathVariable Long id) {
        return projectService.getProjectById(id).getProjectStudents().stream()
                .map(this::toParticipationResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получение полного списка анкет (StudentResponse) всех студентов проекта.
     * @param projectId ID проекта
     * @return Список полных анкет студентов
     */
    @GetMapping("/{projectId}/students")
    @Operation(summary = "Получить полные анкеты студентов", description = "Возвращает список полных карточек (StudentResponse) всех участников проекта")
    public Iterable<StudentResponse> getProjectStudents(
            @Parameter(description = "ID проекта") @PathVariable Long projectId) {
        return projectService.getProjectById(projectId).getProjectStudents().stream()
                .map(ps -> toStudentResponse(ps.getStudent()))
                .collect(Collectors.toList());
    }

    /**
     * Получение информации о конкретном участнике проекта.
     * @param projectId ID проекта
     * @param studentId ID студента
     * @return Информация об участии и оценка
     */
    @GetMapping("/{projectId}/students/{studentId}")
    @Operation(summary = "Получить участие студента", description = "Возвращает статус участия конкретного студента в проекте и его оценку")
    public ParticipationResponse getStudentParticipation(
            @Parameter(description = "ID проекта") @PathVariable Long projectId,
            @Parameter(description = "ID студента") @PathVariable Long studentId) {
        Project project = projectService.getProjectById(projectId);
        ProjectStudent ps = project.getProjectStudents().stream()
                .filter(s -> s.getStudent().getId().equals(studentId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Student is not a participant of this project"));
        
        return toParticipationResponse(ps);
    }

    /**
     * Выставление или изменение оценки студенту за проект.
     * @param projectId ID проекта
     * @param studentId ID студента
     * @param request Объект с новой оценкой
     * @return Обновленная информация об участии
     */
    @PatchMapping("/{projectId}/students/{studentId}")
    @Operation(summary = "Выставить оценку студенту", description = "Позволяет установить или изменить оценку конкретному участнику проекта (0-100)")
    public ParticipationResponse updateStudentGrade(
            @Parameter(description = "ID проекта") @PathVariable Long projectId,
            @Parameter(description = "ID студента") @PathVariable Long studentId,
            @Valid @RequestBody GradeRequest request) {
        var project = projectService.setGrade(projectId, studentId, request.getGrade());
        var ps = project.getProjectStudents().stream()
                .filter(p -> p.getStudent().getId().equals(studentId))
                .findFirst()
                .orElseThrow();
        
        return toParticipationResponse(ps);
    }

    /**
     * Получение агрегированной статистики по проекту.
     * @param id ID проекта
     * @return Словарь со статистическими показателями (средний балл, макс/мин балл)
     */
    @GetMapping("/{id}/stats")
    @Operation(summary = "Получить статистику проекта", description = "Возвращает числовые показатели проекта: кол-во участников, средний, мин и макс баллы")
    public Map<String, Object> getStats(
            @Parameter(description = "ID проекта") @PathVariable Long id) {
        return projectService.getStats(id);
    }

    /**
     * Создание нового проекта.
     * @param request Данные для создания (название, куратор, статус)
     * @return Информация о созданном проекте
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать новый проект", description = "Регистрирует новый проект и закрепляет его за указанным преподавателем")
    public ProjectResponse create(@Valid @RequestBody ProjectCreateRequest request) {
        Project project = new Project();
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setOwner(teacherService.getTeacherById(request.getOwnerId()));
        project.setStatus(request.getStatus() != null ? request.getStatus() : ProjectStatus.planning);
        project.setDeadline(request.getDeadline());
        
        return toResponse(projectService.createProject(project));
    }

    /**
     * Добавление студента в проект.
     * @param projectId ID проекта
     * @param studentId ID студента
     * @return Информация об участнике
     */
    @PostMapping("/{projectId}/students/{studentId}")
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Добавить студента в проект", description = "Присоединяет студента к проекту")
    public ParticipationResponse addStudent(
            @Parameter(description = "ID проекта") @PathVariable Long projectId, 
            @Parameter(description = "ID студента") @PathVariable Long studentId) {
        var project = projectService.addParticipant(projectId, studentId);
        var ps = project.getProjectStudents().stream()
                .filter(p -> p.getStudent().getId().equals(studentId))
                .findFirst()
                .orElseThrow();
        
        return toParticipationResponse(ps);
    }

    /**
     * Исключение студента из проекта.
     * @param projectId ID проекта
     * @param studentId ID студента
     */
    @DeleteMapping("/{projectId}/students/{studentId}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить студента из проекта", description = "Исключает студента из состава участников проекта")
    public void removeStudent(
            @Parameter(description = "ID проекта") @PathVariable Long projectId, 
            @Parameter(description = "ID студента") @PathVariable Long studentId) {
        projectService.removeParticipant(projectId, studentId);
    }

    /**
     * Обновление основных метаданных проекта.
     * @param id ID проекта
     * @param request Обновляемые поля
     * @return Обновленный проект
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить метаданные проекта", description = "Позволяет изменить название, описание, статус или дедлайн проекта")
    public ProjectResponse update(
            @Parameter(description = "ID проекта") @PathVariable Long id, 
            @Valid @RequestBody ProjectPatchRequest request) {
        Project project = projectService.getProjectById(id);
        
        if (request.getTitle() != null) {
            project.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            project.updateStatus(request.getStatus());
        }
        if (request.getDeadline() != null) {
            project.updateDeadline(request.getDeadline());
        }
        
        return toResponse(projectService.createProject(project)); // Standard save
    }

    /**
     * Полное удаление проекта из системы.
     * @param id ID проекта
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить проект", description = "Полностью удаляет проект и все записи об участии студентов в нем")
    public void delete(
            @Parameter(description = "ID проекта") @PathVariable Long id) {
        projectService.deleteProject(id);
    }

    /**
     * Приватный метод для маппинга сущности проекта в Response DTO.
     */
    private ProjectResponse toResponse(Project p) {
        return new ProjectResponse(
                p.getId(),
                p.getTitle(),
                p.getDescription(),
                p.getOwner().getFullName(),
                p.getStatus(),
                p.getCreatedAt(),
                p.getDeadline(),
                p.getStats()
        );
    }

    /**
     * Приватный метод для маппинга сущности студента в Response DTO.
     */
    private StudentResponse toStudentResponse(Student s) {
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

    /**
     * Приватный метод для маппинга связующей сущности участия в Response DTO.
     */
    private ParticipationResponse toParticipationResponse(ProjectStudent ps) {
        return new ParticipationResponse(
                ps.getStudent().getId(),
                ps.getStudent().getFullName(),
                ps.getStudent().getGroup().getName(),
                ps.getGrade()
        );
    }
}
