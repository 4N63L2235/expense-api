package com.portafolio.expenseapi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.portafolio.expenseapi.entity.TransactionType;
public record TransactionRequest(@NotNull TransactionType type, @NotBlank String category, @NotBlank String description, @NotNull @DecimalMin("0.01") BigDecimal amount, @NotNull LocalDate transactionDate) {}
