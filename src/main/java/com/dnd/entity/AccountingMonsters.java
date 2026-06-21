package com.dnd.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "accounting_monsters", schema = "dnd_game")
public class AccountingMonsters {

    @EmbeddedId
    private Id id = new Id();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("sessionId")
    @JoinColumn(name = "id_session_fk")
    private Session session;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("monsterName")
    @JoinColumn(name = "name_monster_fk")
    private Monster monster;

    @Column(name = "resentment")
    private Short resentment = 0;

    @Column(name = "life_status")
    private Short lifeStatus;

    public AccountingMonsters() {
    }

    public AccountingMonsters(Session session, Monster monster, Short resentment, Short lifeStatus) {
        this.session = session;
        this.monster = monster;
        this.resentment = resentment;
        this.lifeStatus = lifeStatus;
        this.id = new Id(session.getId(), monster.getName());
    }

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public Monster getMonster() {
        return monster;
    }

    public void setMonster(Monster monster) {
        this.monster = monster;
    }

    public Short getResentment() {
        return resentment;
    }

    public void setResentment(Short resentment) {
        this.resentment = resentment;
    }

    public Short getLifeStatus() {
        return lifeStatus;
    }

    public void setLifeStatus(Short lifeStatus) {
        this.lifeStatus = lifeStatus;
    }

    @Embeddable
    public static class Id implements Serializable {
        @Column(name = "id_session_fk")
        private Integer sessionId;

        @Column(name = "name_monster_fk", length = 50)
        private String monsterName;

        public Id() {}

        public Id(Integer sessionId, String monsterName) {
            this.sessionId = sessionId;
            this.monsterName = monsterName;
        }

        public Integer getSessionId() { return sessionId; }
        public void setSessionId(Integer sessionId) { this.sessionId = sessionId; }
        public String getMonsterName() { return monsterName; }
        public void setMonsterName(String monsterName) { this.monsterName = monsterName; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Id id = (Id) o;
            return Objects.equals(sessionId, id.sessionId) && Objects.equals(monsterName, id.monsterName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(sessionId, monsterName);
        }
    }
}