package com.example.list_project.controller;

import com.example.list_project.dto.subject.*;
import com.example.list_project.entity.Subject;
import com.example.list_project.services.SubjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Контроллер для работы с учебными дисциплинами (предметами).
 * Позволяет вести справочник предметов, доступных для студентов и преподавателей.
 */
@RestController
@RequestMapping("/subjects")
@Tag(name = "Дисциплины", description = "Управление каталогом учебных предметов")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    /**
     * Получить список всех учебных дисциплин.
     * @return Перечень всех предметов в системе
     */
    @GetMapping
    @Operation(summary = "Получить все предметы", description = "Возвращает полный список учебных дисциплин")
    public Iterable<SubjectResponse> getAll() {
        return StreamSupport.stream(subjectService.getAllSubjects().spliterator(), false)
                .map(s -> new SubjectResponse(s.getId(), s.getName()))
                .collect(Collectors.toList());
    }

    /**
     * Создать новую учебную дисциплину.
     * @param request Запрос с названием предмета
     * @return Созданный объект дисциплины
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать предмет", description = "Добавляет новую дисциплину в общий справочник")
    public SubjectResponse create(@Valid @RequestBody SubjectCreateRequest request) {
        Subject subject = new Subject();
        subject.setName(request.getName());
        Subject saved = subjectService.createSubject(subject);
        return new SubjectResponse(saved.getId(), saved.getName());
    }

    /**
     * Обновить информацию об учебной дисциплине.
     * @param id ID дисциплины
     * @param request Запрос с новыми данными
     * @return Обновленный предмет
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить предмет", description = "Позволяет переименовать существующую дисциплину")
    public SubjectResponse update(
            @Parameter(description = "ID дисциплины") @PathVariable Long id,
            @RequestBody SubjectPatchRequest request) {
        Subject updated = subjectService.updateSubject(id, request);
        return new SubjectResponse(updated.getId(), updated.getName());
    }

    /**
     * Удалить учебную дисциплину из системы.
     * @param id Уникальный идентификатор дисциплины
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить предмет", description = "Удаляет учебную дисциплину из справочника")
    public void delete(
            @Parameter(description = "ID дисциплины") @PathVariable Long id) {
        subjectService.deleteSubject(id);
    }
}
