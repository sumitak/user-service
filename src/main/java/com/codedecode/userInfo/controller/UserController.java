package com.codedecode.userInfo.controller;

import com.codedecode.userInfo.dto.UserDto;
import com.codedecode.userInfo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/addUser")
    public ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto){
        return userService.addUser(userDto);
    }

    @GetMapping("/fetchUserDetailsById/{id}")
    public ResponseEntity<UserDto> fetchUserDetailsById(@PathVariable Integer id){
        return userService.fetchUserDetailsById(id);
    }
}
