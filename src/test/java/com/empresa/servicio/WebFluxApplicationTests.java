package com.empresa.servicio.application;

import com.empresa.servicio.domain.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
class TransactionServiceTest {
    @Autowired
    private TransactionService transactionService;

    @Test
    void processTransaction_shouldReturnValidTransaction() {
        Transaction transaction = new Transaction(UUID.randomUUID(), BigDecimal.TEN, "deposit", LocalDate.now());
        Mono<Transaction> result = transactionService.processTransaction(transaction);
        StepVerifier.create(result)
               .expectNextMatches(t -> t.id().equals(transaction.id()) && t.amount().equals(transaction.amount()) && t.type().equals(transaction.type()) && t.date().equals(transaction.date()))
               .verifyComplete();
    }
}