package com.atlas.bank.atlasbank.service;

import com.atlas.bank.atlasbank.model.Account;

import java.util.List;

public interface IAccountService {
    Account create(Account account);

    List<Account> findAll();

    Account findById(Long id);
}
