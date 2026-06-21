package com.dnd.repository;

import com.dnd.entity.Race;

public class RaceRepository extends GenericRepository<Race, Integer> {
    public RaceRepository() {
        super(Race.class);
    }
}