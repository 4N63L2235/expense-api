package com.portafolio.expenseapi.repository;
import com.portafolio.expenseapi.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.LocalDate;

public interface TransactionRepository extends JpaRepository<Transaction,Long> { List<Transaction> findByTransactionDateBetween(LocalDate start, LocalDate end); }
