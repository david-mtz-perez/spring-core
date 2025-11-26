package com.template.spring.core.web.dto.input;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;


@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Builder.Default
    private String id = UUID.randomUUID().toString();

    @NotNull
    private String name;

    @Email(message = "Email should be valid")
    private String email;

    private String phone;

    @NotNull(message = "Salary is required")
    @PositiveOrZero(message = "Salary must be a positive number or zero")
    private Double salary;

    @NotNull(message = "Years of service is required")
    @Min(value = 0, message = "Years of service cannot be negative")
    private Integer yearsOfService;
}
