package com.example.springbootmvc.Controller;
import com.example.springbootmvc.Model.Pet;
import com.example.springbootmvc.Service.PetService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PetController {
    private static final Logger log = LoggerFactory.getLogger(PetController.class);
    private  final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping("/pet")
    public ResponseEntity<Pet> createPet(@RequestBody @Valid Pet createToPet,Long userId) {

        log.info("createPet: createPet ={}",createToPet);

        var newPet = petService.createPet(createToPet,userId);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newPet);

    }

    @DeleteMapping("/pet/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable("id") Long id,@RequestParam("userId") Long userId) {

        log.info("deletePet: deletePet ={}",id);

        petService.deletePet(id, userId);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();

    }
}
