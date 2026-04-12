package com.example.springbootmvc.Model;

import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

public class PetDto {

    private Long id;

    @NotBlank
    private final String name;
    private final Long UserId;

    public PetDto(Long id, String name, Long userId) {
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
        PetDto petDto = (PetDto) o;
        return Objects.equals(id, petDto.id) && Objects.equals(name, petDto.name) && Objects.equals(UserId, petDto.UserId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, UserId);
    }

    @Override
    public String toString() {
        return "PetDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", UserId=" + UserId +
                '}';
    }
}
