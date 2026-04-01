package com.example.demo.service;

import com.example.demo.request.Type;
import com.example.demo.request.UserRequest;
import com.example.demo.response.UserResponse;
import org.springframework.stereotype.Service;



@Service
public class UserService {


    public UserResponse createUser(UserRequest user, Type type) {
        user.setUsername("IbrahimDib");
        user.setEmail("IbrahimDibpg19@gmail.com");
        type.setCode("0001");
        type.setName("EMPLOYEE");

        return new UserResponse(1L, user.getUsername(), type);
    }

}
