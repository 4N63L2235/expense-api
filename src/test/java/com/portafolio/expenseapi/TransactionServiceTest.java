
package com.portafolio.expenseapi.service;

import com.portafolio.expenseapi.dto.TransactionRequest;
import com.portafolio.expenseapi.dto.TransactionResponse;
import com.portafolio.expenseapi.dto.SummaryResponse;
import com.portafolio.expenseapi.entity.Transaction;
import com.portafolio.expenseapi.entity.TransactionType;
import com.portafolio.expenseapi.exception.ResourceNotFoundException;
import com.portafolio.expenseapi.repository.TransactionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private TransactionService service;

    private TransactionRequest request(
            TransactionType type,
            String category,
            String description,
            BigDecimal amount,
            LocalDate date) {
        return new TransactionRequest(type, category, description, amount, date);
    }

    @Test
    void shouldCreateTransaction() {
        TransactionRequest request = request(
                TransactionType.EXPENSE,
                "Comida",
                "Compra de alimentos",
                new BigDecimal("150.00"),
                LocalDate.of(2026, 12, 22)
        );

        when(repository.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TransactionResponse response = service.create(request);

        assertNotNull(response);
        assertEquals(TransactionType.EXPENSE, response.type());
        assertEquals("Comida", response.category());
        assertEquals(new BigDecimal("150.00"), response.amount());

        verify(repository).save(any(Transaction.class));
    }

    @Test
    void shouldReturnAllTransactions() {
        List<Transaction> transactions = List.of(
                new Transaction(
                        TransactionType.INCOME,
                        "Salario",
                        "Pago mensual",
                        new BigDecimal("5000.00"),
                        LocalDate.of(2026, 12, 1)
                )
        );

        when(repository.findAll()).thenReturn(transactions);

        List<TransactionResponse> response = service.all();

        assertEquals(1, response.size());
        assertEquals("Salario", response.get(0).category());

        verify(repository).findAll();
    }

    @Test
    void shouldGetTransactionById() {
        Transaction transaction = new Transaction(
                TransactionType.EXPENSE,
                "Comida",
                "Alimentos",
                new BigDecimal("100.00"),
                LocalDate.of(2026, 12, 22)
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(transaction));

        TransactionResponse response = service.get(1L);

        assertEquals(TransactionType.EXPENSE, response.type());
        assertEquals("Comida", response.category());

        verify(repository).findById(1L);
    }

    @Test
    void shouldUpdateTransaction() {
        Transaction transaction = new Transaction(
                TransactionType.EXPENSE,
                "Comida",
                "Compra anterior",
                new BigDecimal("100.00"),
                LocalDate.of(2026, 12, 22)
        );

        TransactionRequest updatedRequest = request(
                TransactionType.INCOME,
                "Trabajo",
                "Pago recibido",
                new BigDecimal("2500.00"),
                LocalDate.of(2026, 12, 23)
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(transaction));

        when(repository.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TransactionResponse response =
                service.update(1L, updatedRequest);

        assertEquals(TransactionType.INCOME, response.type());
        assertEquals("Trabajo", response.category());
        assertEquals("Pago recibido", response.description());
        assertEquals(new BigDecimal("2500.00"), response.amount());

        verify(repository).save(transaction);
    }

    @Test
    void shouldDeleteTransaction() {
        when(repository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> service.delete(1L));

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldCalculateFinancialSummary() {
        List<Transaction> transactions = List.of(
                new Transaction(
                        TransactionType.INCOME,
                        "Salario",
                        "Ingreso",
                        new BigDecimal("5000.00"),
                        LocalDate.of(2026, 12, 1)
                ),
                new Transaction(
                        TransactionType.EXPENSE,
                        "Comida",
                        "Alimentos",
                        new BigDecimal("1200.00"),
                        LocalDate.of(2026, 12, 2)
                ),
                new Transaction(
                        TransactionType.EXPENSE,
                        "Transporte",
                        "Gasolina",
                        new BigDecimal("300.00"),
                        LocalDate.of(2026, 12, 3)
                )
        );

        LocalDate start = LocalDate.of(2026, 12, 1);
        LocalDate end = LocalDate.of(2026, 12, 31);

        when(repository.findByTransactionDateBetween(start, end))
                .thenReturn(transactions);

        SummaryResponse response = service.summary(start, end);

        assertEquals(new BigDecimal("5000.00"), response.income());
        assertEquals(new BigDecimal("1500.00"), response.expenses());
        assertEquals(new BigDecimal("3500.00"), response.balance());

        verify(repository).findByTransactionDateBetween(start, end);
    }

    @Test
    void shouldThrowExceptionWhenTransactionDoesNotExist() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.get(99L)
        );
    }
}

