package com.example.springbootmvc.Controller;
import com.example.springbootmvc.Model.UserDto;
import com.example.springbootmvc.Service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/User")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto createToUserDto) {

        log.info("createUser: createUSer ={}", createToUserDto);

        var newUser = userService.createUser(createToUserDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newUser);

    }

    @PutMapping("/User/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable ("id") Long id, @RequestBody @Valid UserDto updateToUserDto) {

        log.info("updateUserId: id={},updateToUserDto={}",id, updateToUserDto);
        return userService.updateUser(id, updateToUserDto);

    }

    @DeleteMapping("/User/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable ("id") Long id) {

        log.info("deleteUser: id={}",id);

        userService.deleteUser(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();

    }

    @GetMapping("/User/{id}")
    public ResponseEntity<UserDto> getByUserId(@PathVariable ("id") Long id) {

        log.info("deleteUser: id={}",id);

        return userService.getByUserId(id);

    }
}
