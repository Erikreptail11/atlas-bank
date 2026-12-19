package com.atlas.bank.atlasbank.service;

import com.atlas.bank.atlasbank.model.Transaction;

import java.math.BigDecimal;

public interface ITransferService {
    Transaction execute(Long fromId, Long toId, BigDecimal amount);
}
