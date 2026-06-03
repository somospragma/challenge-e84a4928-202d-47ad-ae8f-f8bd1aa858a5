package com.empresa.servicio.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record Transaction(UUID id, BigDecimal amount, String type, LocalDate date) {
}