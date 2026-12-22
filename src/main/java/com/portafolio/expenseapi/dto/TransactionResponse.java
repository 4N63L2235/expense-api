package com.portafolio.expenseapi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.portafolio.expenseapi.entity.TransactionType;
public record TransactionResponse(Long id, TransactionType type, String category, String description, BigDecimal amount, LocalDate transactionDate) {}
