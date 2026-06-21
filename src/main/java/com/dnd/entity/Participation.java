package com.dnd.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "participation", schema = "dnd_game")
public class Participation {

    @EmbeddedId
    private Id id = new Id();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("companyId")
    @JoinColumn(name = "title_company_fk")
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("personId")
    @JoinColumn(name = "id_person_fk")
    private Person person;

    public Participation() {
    }

    public Participation(Company company, Person person) {
        this.company = company;
        this.person = person;
        this.id = new Id(company.getId(), person.getId());
    }

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Embeddable
    public static class Id implements Serializable {
        @Column(name = "title_company_fk")
        private Integer companyId;

        @Column(name = "id_person_fk")
        private Integer personId;

        public Id() {}

        public Id(Integer companyId, Integer personId) {
            this.companyId = companyId;
            this.personId = personId;
        }

        // Геттеры, сеттеры, equals и hashCode обязательны для составного ключа
        public Integer getCompanyId() { return companyId; }
        public void setCompanyId(Integer companyId) { this.companyId = companyId; }
        public Integer getPersonId() { return personId; }
        public void setPersonId(Integer personId) { this.personId = personId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Id id = (Id) o;
            return Objects.equals(companyId, id.companyId) && Objects.equals(personId, id.personId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(companyId, personId);
        }
    }
}