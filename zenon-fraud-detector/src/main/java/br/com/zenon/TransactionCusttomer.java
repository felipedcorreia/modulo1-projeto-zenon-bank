package br.com.zenon;

import java.math.BigDecimal;

public record TransactionCusttomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

}
