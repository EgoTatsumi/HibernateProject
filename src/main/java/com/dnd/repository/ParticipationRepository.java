package com.dnd.repository;

import com.dnd.entity.Participation;

public class ParticipationRepository extends GenericRepository<Participation, Participation.Id> {
    public ParticipationRepository() {
        super(Participation.class);
    }
}