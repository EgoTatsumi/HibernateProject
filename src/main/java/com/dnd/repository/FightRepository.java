package com.dnd.repository;

import com.dnd.entity.Fight;

public class FightRepository extends GenericRepository<Fight, Fight.Id> {
    public FightRepository() {
        super(Fight.class);
    }
}