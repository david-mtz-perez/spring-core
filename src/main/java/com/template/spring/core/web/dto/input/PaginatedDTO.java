package com.template.spring.core.web.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PaginatedDTO<D> {

    @Min(value = 1, message = "pageSize must be at least 1")
    private int pageSize;

    @Min(value = 0, message = "currentPage cannot be negative")
    private int currentPage;

    @NotNull(message = "order is required")
    @Valid
    private Order order;

    private D searchFields;

    @Getter
    @Setter
    @AllArgsConstructor
    public static class Order {

        @NotBlank(message = "order.column is required")
        private String column;

        @Pattern(regexp = "(?i)ASC|DESC", message = "order.orderType must be ASC or DESC")
        private String orderType;
    }
}