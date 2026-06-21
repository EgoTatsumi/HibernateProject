package com.dnd.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "fight", schema = "dnd_game")
public class Fight {

    @EmbeddedId
    private Id id = new Id();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("monsterName")
    @JoinColumn(name = "name_monster_fk")
    private Monster monster;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("personId")
    @JoinColumn(name = "id_person_fk")
    private Person person;

    @Column(name = "fight_status")
    private Short fightStatus;

    public Fight() {
    }

    public Fight(Monster monster, Person person, Short fightStatus) {
        this.monster = monster;
        this.person = person;
        this.fightStatus = fightStatus;
        this.id = new Id(monster.getName(), person.getId());
    }

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public Monster getMonster() {
        return monster;
    }

    public void setMonster(Monster monster) {
        this.monster = monster;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Short getFightStatus() {
        return fightStatus;
    }

    public void setFightStatus(Short fightStatus) {
        this.fightStatus = fightStatus;
    }

    @Embeddable
    public static class Id implements Serializable {
        @Column(name = "name_monster_fk", length = 50)
        private String monsterName;

        @Column(name = "id_person_fk")
        private Integer personId;

        public Id() {}

        public Id(String monsterName, Integer personId) {
            this.monsterName = monsterName;
            this.personId = personId;
        }

        public String getMonsterName() { return monsterName; }
        public void setMonsterName(String monsterName) { this.monsterName = monsterName; }
        public Integer getPersonId() { return personId; }
        public void setPersonId(Integer personId) { this.personId = personId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Id id = (Id) o;
            return Objects.equals(monsterName, id.monsterName) && Objects.equals(personId, id.personId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(monsterName, personId);
        }
    }
}