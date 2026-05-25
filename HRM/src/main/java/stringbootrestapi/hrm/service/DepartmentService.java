package stringbootrestapi.hrm.service;

import stringbootrestapi.hrm.model.dto.request.DepartmentRequest;
import stringbootrestapi.hrm.model.dto.response.DepartmentResponse;

public interface DepartmentService {
    DepartmentResponse createDepartment(DepartmentRequest request);
}
