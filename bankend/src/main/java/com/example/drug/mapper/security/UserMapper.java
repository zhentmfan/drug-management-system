package com.example.drug.mapper.security;

import com.example.drug.domain.security.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT id, username, password, active FROM t_user " +
            "WHERE active = 1 AND username = #{username}")
    User getUserByUsername(String username);
}