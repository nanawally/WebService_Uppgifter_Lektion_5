package com.nanawally.WebService_Uppgifter_Lektion_5.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import com.nanawally.WebService_Uppgifter_Lektion_5.model.CustomUser;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/v1/user")
public class UserController {

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(0, "Benny", "123", true),
                    new CustomUser(1, "Frida", "abc", true),
                    new CustomUser(2, "Anton", "987", true),
                    new CustomUser(3, "Arvid", "oik", true),
                    new CustomUser(4, "Arvid", "awd", false)
            )
    );

    @GetMapping("/")
    public List<CustomUser> userList() {
        return userList;
    }

    @GetMapping("/find")
    public List<CustomUser> findUser(
            @RequestParam(value = "username", defaultValue = "Benny")
            String username) {
        List<CustomUser> foundUserList = userList.stream()
                .filter(i -> Objects.equals(i.username(), username))
                .toList();
        return foundUserList;
    }

    @DeleteMapping("/delete/{username}")
    public ResponseEntity<CustomUser> deleteUser(@PathVariable("username") String username) {
        CustomUser customUserToBeDeleted;

        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                customUserToBeDeleted = userList.get(i);
                userList.remove(customUserToBeDeleted);

                return ResponseEntity.status(HttpStatus.OK).body(customUserToBeDeleted);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
