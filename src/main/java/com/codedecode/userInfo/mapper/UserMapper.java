package com.codedecode.userInfo.mapper;

import com.codedecode.userInfo.dto.UserDto;
import com.codedecode.userInfo.entity.UserInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserInfo mapUserDtoToUserInfo(UserDto userDto);
    UserDto mapUserInfoToUserDto(UserInfo userInfo);
}
