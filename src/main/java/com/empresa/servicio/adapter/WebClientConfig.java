package com.empresa.servicio.application;

import com.empresa.servicio.domain.Transaction;
import reactor.core.publisher.Mono;

public interface TransactionService {
    Mono<Transaction> processTransaction(Transaction transaction);
}