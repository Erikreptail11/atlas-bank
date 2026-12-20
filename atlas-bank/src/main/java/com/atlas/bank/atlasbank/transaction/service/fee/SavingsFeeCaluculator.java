package com.atlas.bank.atlasbank.transaction.service.fee;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SavingsFeeCaluculator implements FeeCalculator {
    @Override
    public boolean supports(String accountType) {
        return "SAVINGS".equals(accountType);
    }

    @Override
    public BigDecimal calucalte(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.01"));
    }
}
