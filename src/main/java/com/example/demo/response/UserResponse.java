package com.example.demo.response;


import com.example.demo.request.Type;
import lombok.Getter;
import lombok.Setter;



@Setter
@Getter
public class UserResponse {
    private Long id;
    private String username;
    private Type type;

    public UserResponse(Long id, String username, Type type) {
        this.id=id;
        this.username=username;
        this.type= type;
    }
}
