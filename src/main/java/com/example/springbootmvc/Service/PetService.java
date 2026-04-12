package com.example.springbootmvc.Service;

import com.example.springbootmvc.Model.PetDto;
import com.example.springbootmvc.Model.UserDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class PetService {

    private final UserService userService;
    private Long idPetCount = 0L;
    private final Map<Long, PetDto> petMap ;

    public PetService(UserService userService) {
        this.petMap = new HashMap<>();
        this.userService = userService;
    }

    public PetDto createPet(@Valid PetDto createToPetDto, Long userId) {

        UserDto userDto = userService.getByUserId(userId).getBody();

        Long count = idPetCount++;
        var pet = new PetDto(count, createToPetDto.getName(),userId);
        petMap.put(count,pet);

        userDto.getPets().add(pet);
        userService.updateUser(userId, userDto).getBody();

        return pet;

    }

    public void deletePet(Long id,Long userId) {

        var result = petMap.remove(id);
        if(result==null){
            throw new NoSuchElementException("PetDto not found id=%s".formatted(id));
        }
        var petUserDelet = userService.getByUserId(userId).getBody();
        petUserDelet.getPets().remove(result);
        userService.updateUser(userId,petUserDelet).getBody();

    }

    public ResponseEntity<PetDto> getPetById(Long id) {

        PetDto petDto = Optional.ofNullable(petMap.get(id))
                .orElseThrow(() -> new NoSuchElementException("PetDto not found id=%s".formatted(id)));

        return ResponseEntity.ok(petDto);

    }

    public ResponseEntity<PetDto> updatePet(Long id, @Valid PetDto updateToPetDto) {

        if(petMap.get(id) == null) {

            throw new NoSuchElementException("UserDto not found id=%s".formatted(id));
        }

        var idPet = petMap.get(id);

        var newPet = new PetDto(
                id,
                updateToPetDto.getName(),
                idPet.getUserId());
        petMap.put(id,newPet);

        return ResponseEntity.ok(newPet);

    }
}
