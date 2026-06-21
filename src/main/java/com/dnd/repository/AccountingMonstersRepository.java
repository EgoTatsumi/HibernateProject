package com.dnd.repository;

import com.dnd.entity.AccountingMonsters;

public class AccountingMonstersRepository extends GenericRepository<AccountingMonsters, AccountingMonsters.Id> {
    public AccountingMonstersRepository() {
        super(AccountingMonsters.class);
    }
}