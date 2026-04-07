package com.example.springbootmvc.Model;

import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {


    private Long id;

    @NotBlank
    private final String name;

    @Email
    @NotBlank
    private final String email;

    @Min(0)
    @Max(100)
    private final Integer age;

    private List<Pet>  pets;

    public User(Long id,String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.pets = new ArrayList<>();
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

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return age == user.age && Objects.equals(id, user.id) && Objects.equals(name, user.name) && Objects.equals(pets, user.pets);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, pets);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", pets=" + pets +
                '}';
    }
}
