package com.atlas.bank.atlasbank.service;

import com.atlas.bank.atlasbank.model.Transaction;

import java.util.List;

public interface ITransactionQueryService {
    List<Transaction> getAccountId(Long accountId);
}
