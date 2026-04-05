package crm.employe.service;

import crm.employe.domain.Employe;
import crm.employe.entyti.EmployeEntity;
import crm.employe.repository.EmployeRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeService {

  private static final int SALARY_SCALE = 0;

  private final EmployeRepository employeRepository;

  public EmployeService(EmployeRepository employeRepository) {
    this.employeRepository = employeRepository;
  }

  @Transactional(readOnly = true)
  public List<Employe> findAll() {
    return employeRepository.findAll().stream().map(this::toDomain).toList();
  }

  @Transactional(readOnly = true)
  public Optional<Employe> findById(UUID id) {
    return employeRepository.findById(id).map(this::toDomain);
  }

  public List<Employe> findByName(String name) {
    return employeRepository.findByName(name).stream().map(this::toDomain).toList();
  }

  public List<Employe> findBySalary(BigDecimal salary) {
    return employeRepository.findBySalary(normalizeSalary(salary)).stream()
        .map(this::toDomain)
        .toList();
  }

  @Transactional
  public Employe save(Employe employe) {
    EmployeEntity entity = toEntity(employe);
    return toDomain(employeRepository.saveAndFlush(entity));
  }

  @Transactional
  public void deleteById(UUID id) {
    employeRepository.deleteById(id);
  }

  @Transactional
  public Employe create(String name, BigDecimal salary) {
    return save(new Employe(null, name, normalizeSalary(salary)));
  }

  @Transactional
  public Optional<Employe> updateSalary(UUID id, BigDecimal salary) {
    BigDecimal normalized = normalizeSalary(salary);
    return employeRepository
        .findById(id)
        .map(
            entity -> {
              entity.setSalary(normalized);
              return toDomain(employeRepository.saveAndFlush(entity));
            });
  }

  private static BigDecimal normalizeSalary(BigDecimal salary) {
    if (salary == null) {
      return BigDecimal.ZERO.setScale(SALARY_SCALE, RoundingMode.UNNECESSARY);
    }
    return salary.setScale(SALARY_SCALE, RoundingMode.HALF_UP);
  }

  private Employe toDomain(EmployeEntity entity) {
    BigDecimal salary =
        entity.getSalary() != null
            ? entity.getSalary().setScale(SALARY_SCALE, RoundingMode.UNNECESSARY)
            : BigDecimal.ZERO.setScale(SALARY_SCALE, RoundingMode.UNNECESSARY);
    return new Employe(entity.getId(), entity.getName(), salary);
  }

  private EmployeEntity toEntity(Employe employe) {
    return EmployeEntity.builder()
        .id(employe.getId())
        .name(employe.getName())
        .salary(normalizeSalary(employe.getSalary()))
        .build();
  }
}
