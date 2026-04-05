package crm.employe.dto;

import crm.employe.domain.Employe;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.UUID;

@Schema(description = "Employee")
public record EmployeResponse(
    @Schema(description = "Identifier", example = "550e8400-e29b-41d4-a716-446655440000") UUID id,
    @Schema(description = "Full name", example = "Jane Doe") String name,
    @Schema(
            description = "Salary, whole currency units (scale 0)",
            type = "number",
            example = "75000")
        BigDecimal salary) {

  public static EmployeResponse from(Employe employe) {
    return new EmployeResponse(employe.getId(), employe.getName(), employe.getSalary());
  }
}
