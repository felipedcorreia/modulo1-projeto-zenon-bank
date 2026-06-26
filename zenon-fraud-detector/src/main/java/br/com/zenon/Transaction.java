package br.com.zenon;

import java.math.BigDecimal;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCusttomer origin,
                          TransactionCusttomer recipitent, boolean isFraud, boolean isFlaggedFraud) {

}
