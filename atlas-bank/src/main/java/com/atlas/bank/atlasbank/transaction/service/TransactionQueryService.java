package com.atlas.bank.atlasbank.transaction.service;

import com.atlas.bank.atlasbank.transaction.model.Transaction;
import com.atlas.bank.atlasbank.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionQueryService implements ITransactionQueryService{
    private final TransactionRepository transactionRepository;

    @Override
    public List<Transaction> getAccountId(Long accountId) {
        return transactionRepository.findBySourceAccountIdOrTargetAccountId(accountId, accountId);

    }

}
