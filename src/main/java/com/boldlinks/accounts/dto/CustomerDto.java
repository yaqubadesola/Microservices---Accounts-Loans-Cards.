package com.boldlinks.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerDto {
    @NotEmpty(message = "Customer's name is required")
    @Size(min = 5, max = 30, message = "Name should be between 5 and 30 character length")
    private String name;

    @NotEmpty(message = "Customer's name is required")
    @Email(message = "Customer's email should e properly formatted")
    private String email;

    @Pattern(regexp = "($|[0-9]{10})", message = "mobile number must be 10 digite")
    private String mobileNumber;

    private AccountsDto accountsDto;
}
