package com.portafolio.expenseapi.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name="transactions")
public class Transaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Enumerated(EnumType.STRING) private TransactionType type;
    @NotBlank private String category;
    @NotBlank private String description;
    @DecimalMin("0.01") @Column(nullable=false, precision=12, scale=2) private BigDecimal amount;
    private LocalDate transactionDate;
    public Transaction() {}
    public Transaction(TransactionType type, String category, String description, BigDecimal amount, LocalDate transactionDate) { this.type=type; this.category=category; this.description=description; this.amount=amount; this.transactionDate=transactionDate; }
    public Long getId(){return id;} public TransactionType getType(){return type;} public void setType(TransactionType v){type=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public LocalDate getTransactionDate(){return transactionDate;} public void setTransactionDate(LocalDate v){transactionDate=v;}
}
