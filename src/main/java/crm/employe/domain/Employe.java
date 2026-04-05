package crm.employe.domain;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

  private UUID id;
  private String name;

  /** Зарплата в целых единицах валюты ({@link java.math.BigDecimal#scale()} = 0). */
  private BigDecimal salary;
}
