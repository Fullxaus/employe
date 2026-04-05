package crm.employe.controller;

import crm.employe.dto.CreateEmployeRequest;
import crm.employe.dto.EmployeResponse;
import crm.employe.dto.UpdateSalaryRequest;
import crm.employe.service.EmployeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
@Validated
@Tag(name = "Employees", description = "Create, read, update salary, and delete employees")
public class EmployeController {

  private final EmployeService employeService;

  public EmployeController(EmployeService employeService) {
    this.employeService = employeService;
  }

  @GetMapping
  @Operation(summary = "List all employees")
  public List<EmployeResponse> listAll() {
    return employeService.findAll().stream().map(EmployeResponse::from).toList();
  }

  @PostMapping
  @Operation(summary = "Add an employee")
  public ResponseEntity<EmployeResponse> create(@Valid @RequestBody CreateEmployeRequest request) {
    var saved = employeService.create(request.name(), request.salary());
    return ResponseEntity.status(HttpStatus.CREATED).body(EmployeResponse.from(saved));
  }

  @PatchMapping("/{id}/salary")
  @Operation(summary = "Change employee salary")
  public ResponseEntity<EmployeResponse> updateSalary(
      @PathVariable UUID id, @Valid @RequestBody UpdateSalaryRequest request) {
    return employeService
        .updateSalary(id, request.salary())
        .map(EmployeResponse::from)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete an employee")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    if (employeService.findById(id).isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    employeService.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
