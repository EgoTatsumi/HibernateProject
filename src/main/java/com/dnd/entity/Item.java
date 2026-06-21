package com.dnd.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "item", schema = "dnd_game")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_person_fk", nullable = false)
    private Person person;

    @Column(name = "weight")
    private Short weight;

    @Column(name = "magic_properties", columnDefinition = "text")
    private String magicProperties;

    public Item() {
    }

    public Item(Person person, Short weight, String magicProperties) {
        this.person = person;
        this.weight = weight;
        this.magicProperties = magicProperties;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Short getWeight() {
        return weight;
    }

    public void setWeight(Short weight) {
        this.weight = weight;
    }

    public String getMagicProperties() {
        return magicProperties;
    }

    public void setMagicProperties(String magicProperties) {
        this.magicProperties = magicProperties;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(id, item.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}