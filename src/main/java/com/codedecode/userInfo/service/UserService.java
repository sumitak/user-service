package com.codedecode.userInfo.service;

import com.codedecode.userInfo.dto.UserDto;
import com.codedecode.userInfo.entity.UserInfo;
import com.codedecode.userInfo.mapper.UserMapper;
import com.codedecode.userInfo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public ResponseEntity<UserDto> addUser(UserDto userDto) {
      UserInfo savedUserInfo = userRepo.save(UserMapper.INSTANCE.mapUserDtoToUserInfo(userDto));
      UserDto savedUserDto = UserMapper.INSTANCE.mapUserInfoToUserDto(savedUserInfo);
      return new ResponseEntity<>(savedUserDto, HttpStatus.CREATED);
    }

    public ResponseEntity<UserDto> fetchUserDetailsById(Integer id) {
       Optional<UserInfo> userDetailsOpt = userRepo.findById(id);
       if(userDetailsOpt.isPresent()){
           UserInfo userInfo = userDetailsOpt.get();
           return new ResponseEntity<>(UserMapper.INSTANCE.mapUserInfoToUserDto(userInfo), HttpStatus.FOUND);
       }else{
           return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
       }

    }
}
