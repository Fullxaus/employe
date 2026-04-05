package crm.employe.repository;

import crm.employe.entyti.EmployeEntity;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<EmployeEntity, UUID> {

  List<EmployeEntity> findByName(String name);

  List<EmployeEntity> findBySalary(BigDecimal salary);
}
