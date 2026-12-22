package com.portafolio.expenseapi.service;
import com.portafolio.expenseapi.entity.*;
import com.portafolio.expenseapi.repository.*;
import com.portafolio.expenseapi.dto.*;
import com.portafolio.expenseapi.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class TransactionService {
 private final TransactionRepository repository;
 public TransactionService(TransactionRepository repository){this.repository=repository;}
 public TransactionResponse create(TransactionRequest r){ return response(repository.save(new Transaction(r.type(),r.category(),r.description(),r.amount(),r.transactionDate()))); }
    public List<TransactionResponse> all(){return repository.findAll().stream().map(this::response).toList();}
    public TransactionResponse get(Long id){return response(repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Movimiento no encontrado")));}
    public TransactionResponse update(Long id, TransactionRequest r){Transaction t=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Movimiento no encontrado")); t.setType(r.type());t.setCategory(r.category());t.setDescription(r.description());t.setAmount(r.amount());t.setTransactionDate(r.transactionDate());return response(repository.save(t));}
    public void delete(Long id){if(!repository.existsById(id))throw new ResourceNotFoundException("Movimiento no encontrado");repository.deleteById(id);}
    public SummaryResponse summary(LocalDate start, LocalDate end){List<Transaction> rows=repository.findByTransactionDateBetween(start,end);BigDecimal income=rows.stream().filter(t->t.getType()==TransactionType.INCOME).map(Transaction::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);BigDecimal expenses=rows.stream().filter(t->t.getType()==TransactionType.EXPENSE).map(Transaction::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);return new SummaryResponse(income,expenses,income.subtract(expenses));}
    private TransactionResponse response(Transaction t){return new TransactionResponse(t.getId(),t.getType(),t.getCategory(),t.getDescription(),t.getAmount(),t.getTransactionDate());}
}
