package com.example.springbootmvc.Controller;
import com.example.springbootmvc.Model.PetDto;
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
    public ResponseEntity<PetDto> createPet(@RequestBody @Valid PetDto createToPetDto, Long userId) {

        log.info("createPet: createPet ={}", createToPetDto);

        var newPet = petService.createPet(createToPetDto,userId);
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

    @GetMapping("/pet/{id}")
    public ResponseEntity<PetDto> getPetById(@PathVariable("id") Long id) {
        log.info("getPetById: getPetById ={}",id);

        return petService.getPetById(id);
    }

    @PutMapping("/pet/{id}")
    public ResponseEntity<PetDto> updatePet(@PathVariable ("id") Long id, @RequestBody @Valid PetDto updateToPetDto){

        log.info("updatePet: updatePet ={}", updateToPetDto);
        return  petService.updatePet(id, updateToPetDto);

    }
}
