package com.example.demo;


import com.example.demo.request.RequestDto;
import com.example.demo.request.Type;
import com.example.demo.request.UserRequest;
import com.example.demo.response.UserResponse;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

// Marks this class as a REST controller
@RestController
@RequestMapping("/api")
public class PostApi {

    public final UserService userService;

    public PostApi(UserService userService) {
        this.userService = userService;
    }

    // Simple POST API
    @PostMapping("/test")
    public String handlePost(@RequestBody RequestDto request) {
        return "Received From POST: " + request.getMessage();
    }


    @GetMapping("/test")
    public String testGet(RequestDto request) {
        return "Received From GET: " + request.getMessage();
    }


    @PostMapping("/users")
    public UserResponse createUser(@RequestBody UserRequest request, @RequestBody Type type) {
        return userService.createUser(request, type);
    }

    @GetMapping("/users")
    public UserResponse GetUser(UserRequest request, Type type) {
        return userService.createUser(request, type);
    }
}
