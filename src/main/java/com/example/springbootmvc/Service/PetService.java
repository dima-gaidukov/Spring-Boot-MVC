package com.example.springbootmvc.Service;

import com.example.springbootmvc.Model.Pet;
import com.example.springbootmvc.Model.User;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class PetService {

    private final UserService userService;
    private Long idPetCount = 0L;

    private final Map<Long, Pet> petMap ;


    public PetService(UserService userService) {
        this.petMap = new HashMap<>();
        this.userService = userService;
    }

    public Pet createPet(@Valid Pet createToPet,Long userId) {

        User user = userService.getByUserId(userId);

        Long count = idPetCount++;
        var pet = new Pet(count,createToPet.getName(),userId);
        petMap.put(count,pet);

        user.getPets().add(pet);
        userService.updateUser(userId,user);

        return pet;



    }

    public void deletePet(Long id,Long userId) {

        var result = petMap.remove(id);
        if(result==null){
            throw new NoSuchElementException("Pet not found id=%s".formatted(id));
        }
        var petUserDelet = userService.getByUserId(userId);
        petUserDelet.getPets().remove(result);
        userService.updateUser(userId,petUserDelet);

    }
}
