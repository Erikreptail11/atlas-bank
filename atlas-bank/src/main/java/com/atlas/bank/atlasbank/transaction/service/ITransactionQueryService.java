package com.atlas.bank.atlasbank.transaction.service;

import com.atlas.bank.atlasbank.transaction.model.Transaction;

import java.util.List;

public interface ITransactionQueryService {
    List<Transaction> getAccountId(Long accountId);
}
