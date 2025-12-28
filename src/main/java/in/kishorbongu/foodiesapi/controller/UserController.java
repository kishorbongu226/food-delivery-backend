package in.kishorbongu.foodiesapi.controller;

import in.kishorbongu.foodiesapi.io.UserRequest;
import in.kishorbongu.foodiesapi.io.UserResponse;
import in.kishorbongu.foodiesapi.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody UserRequest request) {
        return userService.registerUser(request);
    }
}
