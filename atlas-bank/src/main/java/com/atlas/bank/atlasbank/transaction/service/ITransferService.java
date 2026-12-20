package com.atlas.bank.atlasbank.transaction.service;

import com.atlas.bank.atlasbank.transaction.model.Transaction;

import java.math.BigDecimal;

public interface ITransferService {
    Transaction execute(Long fromId, Long toId, BigDecimal amount);
}
