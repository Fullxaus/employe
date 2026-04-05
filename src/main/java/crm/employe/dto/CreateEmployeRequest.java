package crm.employe.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "Payload to create an employee")
public record CreateEmployeRequest(
    @NotBlank @Schema(description = "Full name", example = "Jane Doe") String name,
    @NotNull
        @DecimalMin(value = "0", inclusive = true)
        @Schema(
            description = "Salary, whole currency units (scale 0)",
            type = "number",
            example = "75000")
        BigDecimal salary) {}
