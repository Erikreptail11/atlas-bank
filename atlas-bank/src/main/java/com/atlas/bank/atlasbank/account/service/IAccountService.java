package com.atlas.bank.atlasbank.account.service;

import com.atlas.bank.atlasbank.account.model.Account;

import java.util.List;

public interface IAccountService {
    Account create(Account account);

    List<Account> findAll();

    Account findById(Long id);
}
