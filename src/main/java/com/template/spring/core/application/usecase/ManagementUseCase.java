package com.template.spring.core.application.usecase;

import com.template.spring.common.crud.CrudService;
import com.template.spring.core.web.dto.input.EmployeeDTO;

/**
 * This interface represents the primary port used to interact with the domain layer.
 */
public interface ManagementUseCase extends CrudService<String, EmployeeDTO> {
    //Additional use cases here
}
