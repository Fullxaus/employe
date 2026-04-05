package crm.employe.dto;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.math.BigDecimal;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("UpdateSalaryRequest")
class UpdateSalaryRequestTest {

  private Validator validator;

  @BeforeEach
  void setUp() {
    validator = Validation.buildDefaultValidatorFactory().getValidator();
  }

  private Set<ConstraintViolation<UpdateSalaryRequest>> validate(UpdateSalaryRequest request) {
    return validator.validate(request);
  }

  @Test
  @DisplayName("положительная зарплата проходит валидацию")
  void positiveSalaryValid() {
    assertThat(validate(new UpdateSalaryRequest(new BigDecimal("82000")))).isEmpty();
  }

  @Test
  @DisplayName("нулевая зарплата допустима")
  void zeroSalaryAllowed() {
    assertThat(validate(new UpdateSalaryRequest(BigDecimal.ZERO))).isEmpty();
  }

  @Test
  @DisplayName("null зарплата даёт нарушение")
  void nullSalaryRejected() {
    assertThat(validate(new UpdateSalaryRequest(null))).isNotEmpty();
  }

  @Test
  @DisplayName("отрицательная зарплата даёт нарушение")
  void negativeSalaryRejected() {
    assertThat(validate(new UpdateSalaryRequest(new BigDecimal("-1")))).isNotEmpty();
  }
}
