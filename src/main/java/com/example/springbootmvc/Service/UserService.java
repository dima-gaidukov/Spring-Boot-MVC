package com.example.springbootmvc.Service;
import com.example.springbootmvc.Model.User;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    private Long userCount = 0L;

    private final Map<Long, User> userMap ;

    public UserService() {
        this.userMap = new HashMap<>();

    }

    public User createUser(@Valid User createToUser) {

        var count = userCount++;
        var user = new User(count,createToUser.getName(),createToUser.getEmail(),createToUser.getAge());
        userMap.put(count,user);
        return user;

    }

    public User updateUser(Long id, @Valid User updateToUser) {

        if(userMap.get(id) == null) {

            throw new NoSuchElementException("User not found id=%s".formatted(id));
        }

        var newUser = new User(
                id,
                updateToUser.getName(),
                updateToUser.getEmail(),
                updateToUser.getAge());
        userMap.put(id,newUser);
        return newUser;

    }

    public void deleteUser(Long id) {

        var result = userMap.remove(id);
        if(result == null) {
            throw new NoSuchElementException("User not found id=%s".formatted(id));
        }

    }

    public User getByUserId(Long id) {

        return Optional.ofNullable(userMap.get(id))
                .orElseThrow(() -> new NoSuchElementException("User not found id=%s".formatted(id)));


    }
}
