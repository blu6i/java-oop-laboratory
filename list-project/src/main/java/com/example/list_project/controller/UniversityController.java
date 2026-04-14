package com.example.list_project.controller;

import com.example.list_project.dto.NestedItem;
import com.example.list_project.dto.university.*;
import com.example.list_project.entity.University;
import com.example.list_project.services.UniversityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Контроллер для работы с университетами.
 * Обеспечивает классические CRUD-операции и навигацию по структуре вуза.
 */
@RestController
@RequestMapping("/universities")
@Tag(name = "Университеты", description = "Управление списком вузов и их структурой")
public class UniversityController {

    private final UniversityService universityService;

    public UniversityController(UniversityService universityService) {
        this.universityService = universityService;
    }

    /**
     * Получение всех университетов (краткий формат).
     * @return Список университетов в формате ID + Название
     */
    @GetMapping
    @Operation(summary = "Получить список всех вузов", description = "Возвращает краткую информацию (ID и название) всех университетов")
    public Iterable<UniversityResponse> getAll() {
        return StreamSupport.stream(universityService.getAllUniversities().spliterator(), false)
                .map(u -> new UniversityResponse(u.getId(), u.getName()))
                .collect(Collectors.toList());
    }

    /**
     * Получение детальной информации об университете.
     * Возвращает название и списки привязанных кафедр и групп.
     * @param id ID университета
     * @return Детальный ответ с навигационными данными
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали университета", description = "Возвращает полную информацию включая списки его кафедр и групп")
    public UniversityResponse getById(
            @Parameter(description = "ID университета") @PathVariable Long id) {
        University u = universityService.getUniversityById(id);
        UniversityResponse response = new UniversityResponse(u.getId(), u.getName());
        
        // Наполняем навигационные списки
        response.setDepartments(u.getDepartments().stream()
                .map(d -> new NestedItem(d.getId(), d.getName()))
                .collect(Collectors.toList()));
        response.setGroups(u.getGroups().stream()
                .map(g -> new NestedItem(g.getId(), g.getName()))
                .collect(Collectors.toList()));
        
        return response;
    }

    /**
     * Получение сводной статистики университета.
     * @param id ID университета
     * @return Объект со статистическими показателями
     */
    @GetMapping("/{id}/stats")
    @Operation(summary = "Получить статистику вуза", description = "Возвращает агрегированные данные: кол-во студентов, групп, преподавателей и средний балл")
    public UniversityStatsResponse getStats(
            @Parameter(description = "ID университета") @PathVariable Long id) {
        University u = universityService.getUniversityById(id);
        return new UniversityStatsResponse(u.getName(), universityService.getStats(id));
    }

    /**
     * Регистрация нового университета в системе.
     * @param request Запрос с названием вуза
     * @return Созданный объект вуза
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать новый вуз", description = "Регистрирует новый университет в системе")
    public UniversityResponse create(@RequestBody UniversityCreateRequest request) {
        University university = new University();
        university.setName(request.getName());
        University saved = universityService.createUniversity(university);
        return new UniversityResponse(saved.getId(), saved.getName());
    }

    /**
     * Частичное обновление данных университета.
     * @param id ID университета
     * @param request Запрос с новыми данными
     * @return Обновленный объект вуза
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить вуз", description = "Позволяет изменить название существующего университета")
    public UniversityResponse update(
            @Parameter(description = "ID университета") @PathVariable Long id,
            @RequestBody UniversityPatchRequest request) {
        University updated = universityService.updateUniversity(id, request);
        return new UniversityResponse(updated.getId(), updated.getName());
    }

    /**
     * Удаление университета.
     * @param id ID удаляемого университета
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить вуз", description = "Удаляет университет и все связанные с ним данные по цепочке")
    public void delete(
            @Parameter(description = "ID университета") @PathVariable Long id) {
        universityService.deleteUniversity(id);
    }
}
