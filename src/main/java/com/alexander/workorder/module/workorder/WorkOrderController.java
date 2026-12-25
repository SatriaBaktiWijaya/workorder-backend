package com.alexander.workorder.module.workorder;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/work-orders")
@CrossOrigin(origins = "*")
public class WorkOrderController {

    private final WorkOrderService service;

    public WorkOrderController(WorkOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkOrder> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public WorkOrder getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    public List<WorkOrder> search(@RequestParam(defaultValue = "") String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/next-id")
    public Map<String, String> nextId() {
        return Map.of("nextId", service.generateNextId());
    }

    @PostMapping
    public ResponseEntity<WorkOrder> create(@RequestBody WorkOrder workOrder) {
        WorkOrder saved = service.create(workOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public WorkOrder update(@PathVariable String id, @RequestBody WorkOrder workOrder) {
        return service.update(id, workOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String id,
            @RequestHeader(value = "X-User-Role", required = false) String role
    ) {
        service.delete(id, role);
        return ResponseEntity.noContent().build();
    }
}
