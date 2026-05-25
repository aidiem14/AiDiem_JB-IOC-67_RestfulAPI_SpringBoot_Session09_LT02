package stringbootrestapi.hrm.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stringbootrestapi.hrm.model.dto.request.DepartmentRequest;
import stringbootrestapi.hrm.model.dto.response.ApiResponse;
import stringbootrestapi.hrm.model.dto.response.DepartmentResponse;
import stringbootrestapi.hrm.service.DepartmentService;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentResponse>> createDepartment(@Valid @RequestBody DepartmentRequest request) {
        DepartmentResponse createdData = departmentService.createDepartment(request);
        ApiResponse<DepartmentResponse> response = ApiResponse.<DepartmentResponse>builder()
                .status("SUCCESS")
                .message("Tạo phòng ban thành công")
                .data(createdData)
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
