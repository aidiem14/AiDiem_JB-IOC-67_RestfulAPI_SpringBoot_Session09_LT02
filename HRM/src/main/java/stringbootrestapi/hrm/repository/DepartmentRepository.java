package stringbootrestapi.hrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import stringbootrestapi.hrm.model.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
