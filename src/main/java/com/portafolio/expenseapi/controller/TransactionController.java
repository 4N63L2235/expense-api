package com.portafolio.expenseapi.controller;
import com.portafolio.expenseapi.service.TransactionService;
import com.portafolio.expenseapi.dto.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import java.util.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
 private final TransactionService service;
 public TransactionController(TransactionService service){this.service=service;}
 @PostMapping public ResponseEntity<TransactionResponse> create(@Valid @RequestBody TransactionRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
    @GetMapping public List<TransactionResponse> all(){return service.all();}
    @GetMapping("/{id}") public TransactionResponse get(@PathVariable Long id){return service.get(id);}
    @PutMapping("/{id}") public TransactionResponse update(@PathVariable Long id,@Valid @RequestBody TransactionRequest r){return service.update(id,r);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
    @GetMapping("/summary") public SummaryResponse summary(@RequestParam LocalDate start,@RequestParam LocalDate end){if(end.isBefore(start))throw new IllegalArgumentException("La fecha final debe ser posterior o igual a la inicial");return service.summary(start,end);}
}
