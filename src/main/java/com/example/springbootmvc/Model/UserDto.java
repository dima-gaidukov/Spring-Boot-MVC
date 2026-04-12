package com.example.springbootmvc.Model;

import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserDto {


    private Long id;

    @NotBlank
    private final String name;

    @Email
    @NotBlank
    private final String email;

    @Min(0)
    @Max(100)
    private final Integer age;

    private List<PetDto> petDtos;

    public UserDto(Long id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.petDtos = new ArrayList<>();
    }

    public String getEmail() {
        return email;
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

    public int getAge() {
        return age;
    }

    public List<PetDto> getPets() {
        return petDtos;
    }

    public void setPets(List<PetDto> petDtos) {
        this.petDtos = petDtos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserDto userDto = (UserDto) o;
        return age == userDto.age && Objects.equals(id, userDto.id) && Objects.equals(name, userDto.name) && Objects.equals(petDtos, userDto.petDtos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, petDtos);
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", petDtos=" + petDtos +
                '}';
    }
}
