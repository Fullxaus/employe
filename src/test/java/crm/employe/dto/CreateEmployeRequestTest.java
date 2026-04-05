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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("CreateEmployeRequest")
class CreateEmployeRequestTest {

  private Validator validator;

  @BeforeEach
  void setUp() {
    validator = Validation.buildDefaultValidatorFactory().getValidator();
  }

  private Set<ConstraintViolation<CreateEmployeRequest>> validate(CreateEmployeRequest request) {
    return validator.validate(request);
  }

  @Test
  @DisplayName("валидный запрос проходит без нарушений")
  void validRequestHasNoViolations() {
    assertThat(validate(new CreateEmployeRequest("Jane Doe", new BigDecimal("75000")))).isEmpty();
  }

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {" ", "\t", "\n"})
  @DisplayName("пустое или пробельное имя даёт нарушение")
  void blankNameRejected(String name) {
    assertThat(validate(new CreateEmployeRequest(name, BigDecimal.ZERO))).isNotEmpty();
  }

  @Test
  @DisplayName("null зарплата даёт нарушение")
  void nullSalaryRejected() {
    assertThat(validate(new CreateEmployeRequest("X", null))).isNotEmpty();
  }

  @Test
  @DisplayName("отрицательная зарплата даёт нарушение")
  void negativeSalaryRejected() {
    assertThat(validate(new CreateEmployeRequest("X", new BigDecimal("-0.01")))).isNotEmpty();
  }

  @Test
  @DisplayName("нулевая зарплата допустима")
  void zeroSalaryAllowed() {
    assertThat(validate(new CreateEmployeRequest("X", BigDecimal.ZERO))).isEmpty();
  }
}
