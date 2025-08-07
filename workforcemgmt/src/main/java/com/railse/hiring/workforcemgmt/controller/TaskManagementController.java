package com.railse.hiring.workforcemgmt.controller;

import com.railse.hiring.workforcemgmt.common.enums.response.Response;
import com.railse.hiring.workforcemgmt.dto.*;
import com.railse.hiring.workforcemgmt.model.enums.Priority;
import com.railse.hiring.workforcemgmt.service.TaskManagementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task-mgmt")
public class TaskManagementController {
    private final TaskManagementService taskManagementService;

    public TaskManagementController(TaskManagementService taskManagementService) {
        this.taskManagementService = taskManagementService;
    }

    @GetMapping("/{id}")
    public Response<TaskManagementDto> getTaskById(@PathVariable Long id) {
        return new Response<>(taskManagementService.findTaskById(id));
    }

    @PostMapping("/create")
    public Response<List<TaskManagementDto>> createTasks(@RequestBody TaskCreateRequest request) {
        return new Response<>(taskManagementService.createTasks(request));
    }

    @PostMapping("/update")
    public Response<List<TaskManagementDto>> updateTasks(@RequestBody UpdateTaskRequest request) {
        return new Response<>(taskManagementService.updateTasks(request));
    }

    @PostMapping("/assign-by-ref")
    public Response<String> assignByReference(@RequestBody AssignByReferenceRequest request) {
        return new Response<>(taskManagementService.assignByReference(request));
    }


    @PostMapping("/fetch-by-date/v2")
    public Response<List<TaskManagementDto>> fetchByDate(@RequestBody TaskFetchByDateRequest request) {
        return new Response<>(taskManagementService.fetchTasksByDate(request));
    }
    // Update priority of a specific task
    @PostMapping("/update-priority/{taskId}")
    public Response<TaskManagementDto> updatePriority(@PathVariable Long taskId, @RequestParam Priority priority) {
        return new Response<>(taskManagementService.updatePriority(taskId, priority));
    }

    // Fetch tasks by priority
    @GetMapping("/tasks/priority/{priority}")
    public Response<List<TaskManagementDto>> fetchByPriority(@PathVariable Priority priority) {
        return new Response<>(taskManagementService.fetchByPriority(priority));
    }
    @PostMapping("/tasks/{taskId}/comment")
    public Response<TaskManagementDto> addComment(@PathVariable Long taskId, @RequestBody String comment) {
        return new Response<>(taskManagementService.addComment(taskId, comment));
    }


}
