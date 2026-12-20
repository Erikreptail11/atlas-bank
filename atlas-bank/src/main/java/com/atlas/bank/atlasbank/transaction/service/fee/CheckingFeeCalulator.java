package com.atlas.bank.atlasbank.transaction.service.fee;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CheckingFeeCalulator implements FeeCalculator {
    @Override
    public boolean supports(String accountType) {
        return "CHECKING".equals(accountType);
    }

    @Override
    public BigDecimal calucalte(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.015"));
    }
}
