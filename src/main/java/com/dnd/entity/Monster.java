package com.dnd.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "monster", schema = "dnd_game")
public class Monster {

    @Id
    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "strength", nullable = false)
    private Short strength;

    @Column(name = "level", nullable = false)
    private Short level = 1;

    public Monster() {
    }

    public Monster(String name, Short strength, Short level) {
        this.name = name;
        this.strength = strength;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Short getStrength() {
        return strength;
    }

    public void setStrength(Short strength) {
        this.strength = strength;
    }

    public Short getLevel() {
        return level;
    }

    public void setLevel(Short level) {
        this.level = level;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Monster monster = (Monster) o;
        return Objects.equals(name, monster.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}