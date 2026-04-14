package com.example.list_project.controller;

import com.example.list_project.dto.NestedItem;
import com.example.list_project.dto.group.*;
import com.example.list_project.entity.Group;
import com.example.list_project.services.GroupService;
import com.example.list_project.services.UniversityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Контроллер для работы с учебными группами.
 * Позволяет управлять составом групп и их привязкой к университетам.
 */
@RestController
@RequestMapping("/groups")
@Tag(name = "Группы", description = "Управление учебными группами университета")
public class GroupController {

    private final GroupService groupService;
    private final UniversityService universityService;

    public GroupController(GroupService groupService, UniversityService universityService) {
        this.groupService = groupService;
        this.universityService = universityService;
    }

    /**
     * Получить список всех учебных групп.
     * 
     * @return Список групп (краткая информация)
     */
    @GetMapping
    @Operation(summary = "Получить все группы", description = "Возвращает список всех групп с указанием их вузов")
    public Iterable<GroupResponse> getAll() {
        return StreamSupport.stream(groupService.getAllGroups().spliterator(), false)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Получить детальную информацию о группе по ID.
     * 
     * @param id Уникальный идентификатор группы
     * @return Полная информация о группе, включая список студентов
     */
    @GetMapping("/{id}")
    @Operation(summary = "Получить детали группы", description = "Возвращает информацию о группе и полный список ее студентов")
    public GroupResponse getById(
            @Parameter(description = "ID группы") @PathVariable Long id) {
        Group g = groupService.getGroupById(id);
        GroupResponse response = toResponse(g);

        // Наполняем детали студентов (навигационный API)
        response.setStudents(g.getStudents().stream()
                .map(s -> new NestedItem(s.getId(), s.getFullName()))
                .collect(Collectors.toList()));

        return response;
    }

    /**
     * Создать новую учебную группу.
     * 
     * @param request Данные для создания (название, ID университета)
     * @return Созданная группа
     */
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    @Operation(summary = "Создать группу", description = "Регистрирует новую учебную группу в указанном университете")
    public GroupResponse create(@Valid @RequestBody GroupCreateRequest request) {
        Group group = new Group();
        group.setName(request.getName());
        group.setUniversity(universityService.getUniversityById(request.getUniversityId()));

        return toResponse(groupService.createGroup(group));
    }

    /**
     * Частично обновить данные существующей группы.
     * 
     * @param id      ID группы
     * @param request Обновляемые поля
     * @return Обновленная группа
     */
    @PatchMapping("/{id}")
    @Operation(summary = "Обновить группу", description = "Позволяет изменить название группы или перевести ее в другой вуз")
    public GroupResponse update(
            @Parameter(description = "ID группы") @PathVariable Long id,
            @Valid @RequestBody GroupPatchRequest request) {
        return toResponse(groupService.updateGroup(id, request));
    }

    /**
     * Удалить учебную группу.
     * 
     * @param id ID группы
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить группу", description = "Удаляет группу из системы")
    public void delete(
            @Parameter(description = "ID группы") @PathVariable Long id) {
        groupService.deleteGroup(id);
    }

    /**
     * Вспомогательный метод маппинга сущности в Response DTO.
     */
    private GroupResponse toResponse(Group g) {
        return new GroupResponse(g.getId(), g.getName(), g.getUniversity().getName());
    }
}
