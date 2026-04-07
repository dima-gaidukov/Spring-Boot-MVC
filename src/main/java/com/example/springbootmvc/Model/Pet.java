package com.example.springbootmvc.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class Pet {


    private Long id;

    @NotBlank
    private final String name;


    private final Long UserId;

    public Pet(Long id,String name, Long userId) {
        this.id = id;
        this.name = name;
        this.UserId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public Long getUserId() {
        return UserId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pet pet = (Pet) o;
        return Objects.equals(id, pet.id) && Objects.equals(name, pet.name) && Objects.equals(UserId, pet.UserId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, UserId);
    }

    @Override
    public String toString() {
        return "Pet{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", UserId=" + UserId +
                '}';
    }
}
