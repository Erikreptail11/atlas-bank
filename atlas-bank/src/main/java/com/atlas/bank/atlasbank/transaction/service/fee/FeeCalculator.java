package com.atlas.bank.atlasbank.transaction.service.fee;

import java.math.BigDecimal;

public interface FeeCalculator {
    boolean supports (String accountType);
    BigDecimal calucalte (BigDecimal amount);
}
