package crm.employe.service;

import static org.assertj.core.api.Assertions.assertThat;

import crm.employe.domain.Employe;
import crm.employe.repository.EmployeRepository;
import crm.work.Application;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("EmployeService")
class EmployeServiceTest {

  @Autowired private EmployeService employeService;
  @Autowired private EmployeRepository employeRepository;

  @Test
  @DisplayName("create округляет дробную зарплату до целых (HALF_UP)")
  void createRoundsSalaryToScale0() {
    Employe saved = employeService.create("R", new BigDecimal("10000.6"));
    assertThat(saved.getSalary()).isEqualByComparingTo(new BigDecimal("10001"));

    assertThat(employeRepository.findById(saved.getId()))
        .hasValueSatisfying(
            entity -> assertThat(entity.getSalary()).isEqualByComparingTo(new BigDecimal("10001")));
  }

  @Test
  @DisplayName("null зарплата при создании трактуется как 0")
  void nullSalaryBecomesZero() {
    Employe saved = employeService.create("Zero", null);
    assertThat(saved.getSalary()).isEqualByComparingTo(BigDecimal.ZERO);
  }

  @Test
  @DisplayName("findBySalary находит по нормализованному значению")
  void findBySalary() {
    employeService.create("A", new BigDecimal("50000.00"));
    assertThat(employeService.findBySalary(new BigDecimal("50000"))).hasSize(1);
    assertThat(employeService.findBySalary(new BigDecimal("50000.0"))).hasSize(1);
  }

  @Test
  @DisplayName("findByName и updateSalary")
  void findByNameAndUpdateSalary() {
    employeService.create("UniqueName", BigDecimal.TEN);
    assertThat(employeService.findByName("UniqueName")).hasSize(1);

    Employe created = employeService.findByName("UniqueName").getFirst();
    UUID id = created.getId();

    var updated = employeService.updateSalary(id, new BigDecimal("99"));
    assertThat(updated).isPresent();
    assertThat(updated.get().getSalary()).isEqualByComparingTo(new BigDecimal("99"));

    assertThat(employeService.findById(id))
        .hasValueSatisfying(e -> assertThat(e.getSalary().intValueExact()).isEqualTo(99));
  }

  @Test
  @DisplayName("updateSalary для несуществующего id возвращает пустой Optional")
  void updateSalaryMissingId() {
    UUID random = UUID.fromString("aaaaaaaa-bbbb-4ccc-dddd-eeeeeeeeeeee");
    assertThat(employeService.updateSalary(random, BigDecimal.ONE)).isEmpty();
  }

  @Test
  @DisplayName("save обновляет существующую запись")
  void saveUpdatesExisting() {
    Employe created = employeService.create("Up", BigDecimal.ONE);
    Employe patch = new Employe(created.getId(), "UpRenamed", new BigDecimal("42"));
    Employe saved = employeService.save(patch);
    assertThat(saved.getName()).isEqualTo("UpRenamed");
    assertThat(saved.getSalary()).isEqualByComparingTo(new BigDecimal("42"));
  }
}
