package com.atlas.bank.atlasbank.service;

import com.atlas.bank.atlasbank.model.Transaction;
import com.atlas.bank.atlasbank.repository.TransactionRepository;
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
