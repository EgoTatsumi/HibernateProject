package com.dnd.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "race", schema = "dnd_game")
public class Race {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_race")
    private Integer id;

    @Column(name = "race_name", length = 50, nullable = false)
    private String raceName;

    public Race() {
    }

    public Race(String raceName) {
        this.raceName = raceName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRaceName() {
        return raceName;
    }

    public void setRaceName(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Race race = (Race) o;
        return Objects.equals(id, race.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}