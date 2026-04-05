package crm.employe.dto;

import static org.assertj.core.api.Assertions.assertThat;

import crm.employe.domain.Employe;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("EmployeResponse")
class EmployeResponseTest {

  @Test
  @DisplayName("from копирует поля доменной модели")
  void fromMapsEmployeFields() {
    UUID id = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
    Employe employe = new Employe(id, "Jane Doe", new BigDecimal("75000"));

    EmployeResponse response = EmployeResponse.from(employe);

    assertThat(response.id()).isEqualTo(id);
    assertThat(response.name()).isEqualTo("Jane Doe");
    assertThat(response.salary()).isEqualByComparingTo(new BigDecimal("75000"));
  }
}
