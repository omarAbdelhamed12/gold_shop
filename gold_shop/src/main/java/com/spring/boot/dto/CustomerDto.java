package com.spring.boot.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerDto {
    private Long id;
    @NotBlank(message = "Name is required")
    @Size(min = 10, max = 50, message = "Name must be between 10 and 50 characters")
    private String name;
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Phone must contain 10 to 15 digits")
    private String phone;
    @Size( min = 4 , max = 100, message = "Address must not exceed 100 characters")
    private String address;
    @DecimalMin(value = "0.0", message = "Debt cannot be negative")
    private Double debt = 0.0;
}
