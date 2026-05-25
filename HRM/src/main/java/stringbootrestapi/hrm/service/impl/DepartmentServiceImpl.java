package stringbootrestapi.hrm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.hrm.model.dto.request.DepartmentRequest;
import stringbootrestapi.hrm.model.dto.response.DepartmentResponse;
import stringbootrestapi.hrm.model.entity.Department;
import stringbootrestapi.hrm.repository.DepartmentRepository;
import stringbootrestapi.hrm.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        Department department = Department.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        Department savedDepartment = departmentRepository.save(department);

        return DepartmentResponse.builder()
                .id(savedDepartment.getId())
                .name(savedDepartment.getName())
                .description(savedDepartment.getDescription())
                .build();
    }
}
