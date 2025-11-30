package com.boldlinks.accounts.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountsDto {
    @Pattern(regexp = "($|[0-9]{10})", message = "Account number must be 10 digite")
    @NotEmpty(message = "Account number can't be empty")
    private Long accountNumber;

    @NotEmpty(message = "Account Type's name is required")
    private String accountType;

    @NotEmpty(message = "Branch Address's name is required")
    private String branchAddress;
}
