package com.template.spring.core.web.controller;

import com.template.spring.common.crud.CrudController;
import com.template.spring.core.application.mapper.EmployeeMapper;
import com.template.spring.core.application.service.EmployeeService;
import com.template.spring.core.domain.model.Employee;
import com.template.spring.core.infrastructure.persistence.repository.EmployeeDBO;
import com.template.spring.core.web.dto.input.EmployeeDTO;
import com.template.spring.core.web.dto.output.EmployeeDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.template.spring.core.application.exception.UnknownEntityException;

@RestController
@RequestMapping("/employees")
public class EmployeeController extends CrudController<Employee, String, EmployeeDTO, EmployeeDBO, EmployeeDTOResponse> {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService service, @Qualifier("employeeMapperImpl") EmployeeMapper mapper) {
        super(service, mapper);
        this.employeeService = service;
    }

    @Operation(summary = "Calculate employee's total salary with longevity bonus", 
              description = "Calculates the total salary for an employee including their longevity bonus based on years of service.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Successfully calculated total salary with bonus",
                   content = @Content(schema = @Schema(implementation = Double.class))),
        @ApiResponse(responseCode = "404", description = "Employee not found",
                   content = @Content(schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/{id}/salary-with-bonus")
    public ResponseEntity<Double> calculateSalaryWithBonus(
            @Parameter(description = "ID of the employee to calculate salary for", required = true)
            @PathVariable String id) throws UnknownEntityException {
        Double totalSalary = employeeService.calculateSalaryWithLongevityBonus(id);
        return ResponseEntity.ok(totalSalary);
    }
}
