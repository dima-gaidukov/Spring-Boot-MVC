package com.example.springbootmvc.Service;
import com.example.springbootmvc.Model.UserDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    private Long userCount = 0L;

    private final Map<Long, UserDto> userMap ;

    public UserService() {
        this.userMap = new HashMap<>();

    }

    public UserDto createUser(@Valid UserDto createToUserDto) {

        var count = userCount++;
        var user = new UserDto(count, createToUserDto.getName(), createToUserDto.getEmail(), createToUserDto.getAge());
        userMap.put(count,user);
        return user;

    }

    public ResponseEntity<UserDto> updateUser(Long id, @Valid UserDto updateToUserDto) {

        if(userMap.get(id) == null) {

            throw new NoSuchElementException("UserDto not found id=%s".formatted(id));
        }

        var newUser = new UserDto(
                id,
                updateToUserDto.getName(),
                updateToUserDto.getEmail(),
                updateToUserDto.getAge());
        userMap.put(id,newUser);
        return ResponseEntity.ok(newUser);

    }

    public void deleteUser(Long id) {

        var result = userMap.remove(id);
        if(result == null) {
            throw new NoSuchElementException("UserDto not found id=%s".formatted(id));
        }

    }

    public ResponseEntity<UserDto> getByUserId(Long id) {

        UserDto userDto = Optional.ofNullable(userMap.get(id))
                .orElseThrow(() -> new NoSuchElementException("UserDto not found id=%s".formatted(id)));

        return ResponseEntity.ok(userDto);

    }
}
