package crm.employe.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "Payload to update an employee salary")
public record UpdateSalaryRequest(
    @NotNull
        @DecimalMin(value = "0", inclusive = true)
        @Schema(
            description = "New salary, whole currency units (scale 0)",
            type = "number",
            example = "82000")
        BigDecimal salary) {}
