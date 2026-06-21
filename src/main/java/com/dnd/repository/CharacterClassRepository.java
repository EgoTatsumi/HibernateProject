package com.dnd.repository;

import com.dnd.entity.CharacterClass;

public class CharacterClassRepository extends GenericRepository<CharacterClass, Integer> {
    public CharacterClassRepository() {
        super(CharacterClass.class);
    }
}