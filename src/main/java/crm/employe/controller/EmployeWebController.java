package crm.employe.controller;

import crm.employe.dto.EmployeResponse;
import crm.employe.service.EmployeService;
import gg.jte.TemplateEngine;
import gg.jte.output.StringOutput;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeWebController {

  private final EmployeService employeService;
  private final TemplateEngine templateEngine;

  public EmployeWebController(EmployeService employeService, TemplateEngine templateEngine) {
    this.employeService = employeService;
    this.templateEngine = templateEngine;
  }

  /**
   * Прямой вызов {@link TemplateEngine#render} — в fat-jar / Docker надёжнее, чем {@code return
   * "employe/index"} через ViewResolver (precompiled JTE).
   */
  @GetMapping({"/", "/employe", "/employees"})
  public ResponseEntity<String> index() {
    var employees = employeService.findAll().stream().map(EmployeResponse::from).toList();
    var output = new StringOutput();
    templateEngine.render("employe/index.jte", Map.of("employees", employees), output);
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_TYPE, "text/html;charset=UTF-8")
        .body(output.toString());
  }

  @PostMapping({"/employe", "/employees"})
  public String create(@RequestParam String name, @RequestParam BigDecimal salary) {
    employeService.create(name.trim(), salary);
    return "redirect:/employees";
  }

  @PostMapping({"/employe/{id}/salary", "/employees/{id}/salary"})
  public String updateSalary(@PathVariable UUID id, @RequestParam BigDecimal salary) {
    employeService.updateSalary(id, salary);
    return "redirect:/employees";
  }

  @PostMapping({"/employe/{id}/delete", "/employees/{id}/delete"})
  public String delete(@PathVariable UUID id) {
    employeService.deleteById(id);
    return "redirect:/employees";
  }
}
